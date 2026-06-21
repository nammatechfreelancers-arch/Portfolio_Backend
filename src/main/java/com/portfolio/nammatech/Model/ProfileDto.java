package com.portfolio.nammatech.Model;


import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDto {

    private Long id;

    private String headline;

    private String tagline;

    private String bio;

    private String profileImage;

    private String coverImage;

    private String resumeUrl;

    private String address;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private String availabilityStatus;

    private Double yearsOfExperience;

    private String portfolioUrl;

    private Long userId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
