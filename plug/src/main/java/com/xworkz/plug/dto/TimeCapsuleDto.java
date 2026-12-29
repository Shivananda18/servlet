package com.xworkz.plug.dto;
import lombok.Data;

import java.time.LocalDate;

@Data

public class TimeCapsuleDto {
    private String senderName;
    private String recipientEmail;
    private LocalDate unlockDate;
    private String secretMessage;

}
