package com.portfolio.nammatech.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "social_links")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SocialLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String platformName;

    private String profileUrl;

    private Integer displayOrder;

    private Boolean active;

    @ManyToOne
    @JoinColumn(name = "profile_id")
    private Profile profile;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
