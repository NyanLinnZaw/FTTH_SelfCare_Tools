package com.example.ftth_selfcare_tools.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class FtthUserDto {

    private String ftthAccountId;
    private LocalDateTime createdAt;
    private String status;
    private String phoneNumber;
}
