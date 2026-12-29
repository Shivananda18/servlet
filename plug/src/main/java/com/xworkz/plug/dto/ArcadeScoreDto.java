package com.xworkz.plug.dto;

import lombok.Data;

@Data
public class ArcadeScoreDto {
    private String playerInitials;
    private String arcadeMachine;
    private long finalScore;
    private int coinsUsed;
}
