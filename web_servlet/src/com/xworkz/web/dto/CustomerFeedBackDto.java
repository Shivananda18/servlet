package com.xworkz.web.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
public class CustomerFeedBackDto {

    private String fullName;
    private String email;
    private long phoneNumber;
    private String city;
    private int age;
    private String visitDate;
    private int orderId;
    private String productName;
    private double rating;
    private String[] likes;
    private boolean recommended;
    private boolean buyAgain;
    private String favoriteFeature;
    private String suggestions;
    private String comments;
    private String file;

}
