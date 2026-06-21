package com.portfolio.nammatech.Model;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleDto {

    private Long id;

    private String roleName;

    private String roleDescription;
}
