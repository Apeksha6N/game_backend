package com.playgames.gamesystem.controllers;

import com.playgames.gamesystem.dto.MemberDto;
import com.playgames.gamesystem.dto.MemberSearchResponseDto;
import com.playgames.gamesystem.services.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    // Create member
    @PostMapping
    public MemberDto create(@RequestBody MemberDto dto) {
        return memberService.create(dto);
    }

    // Get all members
    @GetMapping
    public List<MemberDto> findAll() {
        return memberService.findAll();
    }

    // Get member by ID
    @GetMapping("/{id}")
    public MemberDto findById(@PathVariable String id) {
        return memberService.findById(id);
    }

    // Update member
    @PutMapping("/{id}")
    public MemberDto update(@PathVariable String id, @RequestBody MemberDto dto) {
        return memberService.update(id, dto);
    }

    // Delete member
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return memberService.delete(id);
    }

    // Get member by phone
    @GetMapping("/search")
    public MemberDto findByPhone(@RequestParam String phone) {
        return memberService.findByPhone(phone);
    }

    // ✅ Full profile: member + recharges + games + played history
    @GetMapping("/profile")
    public MemberSearchResponseDto getProfile(@RequestParam String phone) {
        return memberService.getMemberProfileByPhone(phone);
    }
}
