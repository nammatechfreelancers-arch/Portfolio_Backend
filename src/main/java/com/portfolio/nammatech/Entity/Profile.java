package com.portfolio.nammatech.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String headline;

    private String tagline;

    @Column(columnDefinition = "TEXT")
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

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "profile", cascade = CascadeType.ALL)
    private List<SocialLink> socialLinks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
