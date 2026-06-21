package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Long id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private Boolean active;

    private Boolean emailVerified;

    private LocalDateTime lastLogin;

    private Long roleId;

    private Long profileId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
