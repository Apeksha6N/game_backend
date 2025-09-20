package com.playgames.gamesystem.dto;

import java.util.List;

public class MemberSearchResponseDto {
    private MemberDto member;
    private List<RechargeDto> rechargeHistory;
    private List<GameDto> games;
    private List<PlayedHistoryDto> playedHistory;

    // Getters and Setters
    public MemberDto getMember() { return member; }
    public void setMember(MemberDto member) { this.member = member; }

    public List<RechargeDto> getRechargeHistory() { return rechargeHistory; }
    public void setRechargeHistory(List<RechargeDto> rechargeHistory) { this.rechargeHistory = rechargeHistory; }

    public List<GameDto> getGames() { return games; }
    public void setGames(List<GameDto> games) { this.games = games; }

    public List<PlayedHistoryDto> getPlayedHistory() { return playedHistory; }
    public void setPlayedHistory(List<PlayedHistoryDto> playedHistory) { this.playedHistory = playedHistory; }
}
