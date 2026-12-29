package com.xworkz.plug.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class UfoSightingDto {

    private String witnessAlias;
    private String coordinatesOrCity;
    private String craftShape;
    private LocalTime sightingTime;
    private Boolean abductionAttempted;
}
