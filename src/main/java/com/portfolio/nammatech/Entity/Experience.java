package com.portfolio.nammatech.Entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
@Entity
@Table(name = "experiences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Experience {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    private String companyName;

    private String industryName;

    private String companyLogo;

    private String employmentType;

    private Boolean currentlyWorking;

    private LocalDate startDate;

    private LocalDate endDate;

    private String workDescription1;

    private String workDescription2;

    private String workDescription3;

    private String workDescription4;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
            name = "experience_skills",
            joinColumns = @JoinColumn(name = "experience_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> skills;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
