package com.portfolio.nammatech.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest {

    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
}
