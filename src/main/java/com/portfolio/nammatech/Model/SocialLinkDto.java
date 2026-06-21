package com.portfolio.nammatech.Model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SocialLinkDto {

    private Long id;

    private String platformName;

    private String profileUrl;

    private Integer displayOrder;

    private Boolean active;

    private Long profileId;
}
