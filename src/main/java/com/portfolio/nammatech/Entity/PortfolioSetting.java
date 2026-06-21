package com.portfolio.nammatech.Entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "portfolio_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PortfolioSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String portfolioTitle;

    private String portfolioSubtitle;

    private String seoTitle;

    private String seoDescription;

    private String primaryColor;

    private String secondaryColor;

    private String themeMode;

    private String logoUrl;

    private String faviconUrl;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
