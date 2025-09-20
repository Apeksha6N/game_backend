package com.playgames.gamesystem.services;

import com.playgames.gamesystem.dto.GameDto;
import com.playgames.gamesystem.dto.MemberDto;
import com.playgames.gamesystem.dto.MemberSearchResponseDto;
import com.playgames.gamesystem.dto.PlayedHistoryDto;
import com.playgames.gamesystem.dto.RechargeDto;
import com.playgames.gamesystem.entities.Game;
import com.playgames.gamesystem.entities.Member;
import com.playgames.gamesystem.entities.Recharge;
import com.playgames.gamesystem.entities.Transaction;
import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;
import com.playgames.gamesystem.repositories.GameRepository;
import com.playgames.gamesystem.repositories.MemberRepository;
import com.playgames.gamesystem.repositories.RechargeRepository;
import com.playgames.gamesystem.repositories.TransactionRepository;

import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class MemberService {

    private static final Logger log = LoggerFactory.getLogger(MemberService.class);

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private RechargeRepository rechargeRepository;

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // Convert Member Entity to DTO
    public MemberDto toDto(Member member) {
        return new MemberDto(
            member.getId(),
            member.getName(),
            member.getPhone(),
            member.getBalance()
        );
    }

    // Convert Game Entity to DTO
    public GameDto toGameDto(Game game) {
        return new GameDto(
            game.getId(),
            game.getName(),
            game.getDescription(),
            game.getPrice()
        );
    }

    // Convert Recharge Entity to DTO
    public RechargeDto toRechargeDto(Recharge recharge) {
        RechargeDto dto = new RechargeDto();
        dto.setAmount(recharge.getAmount());
        dto.setDateTime(recharge.getDateTime());
        return dto;
    }

    // Convert Transaction → PlayedHistoryDto
    private PlayedHistoryDto toPlayedHistoryDto(Transaction txn) {
        // Fetch game by its ID to get name
        String gameName = gameRepository.findById(txn.getGameId().toHexString())
                            .map(Game::getName)
                            .orElse("Unknown Game");
        return new PlayedHistoryDto(
            gameName,
            txn.getAmount(),
            txn.getDateTime()
        );
    }

    // Create a new member
    public MemberDto create(MemberDto dto) {
        log.info("Creating member: {}", dto.getName());
        Member member = new Member(dto.getName(), dto.getPhone(), dto.getBalance());
        member.setId(null);  // Let MongoDB generate ID
        validate(member);
        member = memberRepository.save(member);
        return toDto(member);
    }

    // Get all members
    public List<MemberDto> findAll() {
        log.info("Fetching all members");
        return memberRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // Get member by ID
    public MemberDto findById(String id) {
        log.info("Finding member by id: {}", id);
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + id));
        return toDto(member);
    }

    // Update member by ID
    public MemberDto update(String id, MemberDto dto) {
        log.info("Updating member with id: {}", id);
        Member existing = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found: " + id));
        existing.setName(dto.getName());
        existing.setPhone(dto.getPhone());
        existing.setBalance(dto.getBalance());
        validate(existing);
        Member updated = memberRepository.save(existing);
        return toDto(updated);
    }

    // Delete member by ID
    public boolean delete(String id) {
        log.info("Deleting member with id: {}", id);
        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Member not found: " + id);
        }
        memberRepository.deleteById(id);
        return true;
    }

    // Find member by phone (just profile)
    public MemberDto findByPhone(String phone) {
        log.info("Searching for member with phone: {}", phone);
        Member member = memberRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with phone: " + phone));
        return toDto(member);
    }

    // Get full profile: member + recharges + games + played history
    public MemberSearchResponseDto getMemberProfileByPhone(String phone) {
        log.info("Fetching full profile for member with phone: {}", phone);

        Member member = memberRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with phone: " + phone));

        String memberIdStr = member.getId();
        ObjectId memberObjId;
        try {
            memberObjId = new ObjectId(memberIdStr);
        } catch (IllegalArgumentException e) {
            // If the member.id is invalid as ObjectId, but usually it's valid
            throw new ResourceNotFoundException("Invalid member ID format: " + memberIdStr);
        }

        MemberDto memberDto = toDto(member);

        // Recharge history
        List<RechargeDto> rechargeHistory = rechargeRepository
                .findByMemberId(memberObjId)
                .stream()
                .map(this::toRechargeDto)
                .collect(Collectors.toList());

        // Games
        List<GameDto> games = gameRepository
                .findAll()
                .stream()
                .map(this::toGameDto)
                .collect(Collectors.toList());

        // Played history via transactions
        List<PlayedHistoryDto> playedHistory = transactionRepository
                .findByMemberId(memberObjId)
                .stream()
                .map(this::toPlayedHistoryDto)
                .collect(Collectors.toList());

        MemberSearchResponseDto response = new MemberSearchResponseDto();
        response.setMember(memberDto);
        response.setRechargeHistory(rechargeHistory);
        response.setGames(games);
        response.setPlayedHistory(playedHistory);

        return response;
    }

    private void validate(Member member) {
        log.info(">>> VALIDATING MEMBER: {}", member);

        if (member.getBalance() < 0) {
            log.error("Balance cannot be negative for member: {}", member.getName());
            throw new BusinessException("Balance cannot be negative");
        }

        if (member.getName() == null || member.getName().trim().isEmpty()) {
            log.error("Name cannot be empty");
            throw new BusinessException("Name cannot be empty");
        }

        if (member.getPhone() == null || !member.getPhone().matches("\\d{10}")) {
            log.error("Phone must be a 10-digit number");
            throw new BusinessException("Phone must be a valid 10-digit number");
        }
    }
}
