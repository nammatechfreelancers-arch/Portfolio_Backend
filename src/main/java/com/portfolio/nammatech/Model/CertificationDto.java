package com.portfolio.nammatech.Model;



import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationDto {

    private Long id;

    private String certificationName;

    private String issuer;

    private String credentialId;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private String certificateUrl;

    private Long userId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
