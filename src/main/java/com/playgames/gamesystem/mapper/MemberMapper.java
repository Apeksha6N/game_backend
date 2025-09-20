package com.playgames.gamesystem.mapper;

import com.playgames.gamesystem.dto.MemberDto;
import com.playgames.gamesystem.entities.Member;
public class MemberMapper {
    public static MemberDto toDto(Member member) {
        MemberDto dto = new MemberDto();
        dto.setId(member.getId());
        dto.setName(member.getName());
        dto.setPhone(member.getPhone());
        dto.setBalance(member.getBalance());
      
        return dto;
    }
}