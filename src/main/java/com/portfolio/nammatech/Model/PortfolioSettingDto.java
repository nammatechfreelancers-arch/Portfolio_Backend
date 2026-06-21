package com.portfolio.nammatech.Model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSettingDto {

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

    private Long userId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
