package com.portfolio.nammatech.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "educations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String degreeName;

    private String institutionName;

    private String institutionLogo;

    private String branch;

    private Double cgpa;

    private Double cgpaOutOf;

    private Integer startYear;

    private Integer endYear;

    private Integer passedOutYear;

    private String courseDescription1;

    private String courseDescription2;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
