package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactMessageDto {

    private Long id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String subject;

    private String message;

    private String status;

    private LocalDateTime repliedAt;

    private LocalDateTime createdAt;
}
