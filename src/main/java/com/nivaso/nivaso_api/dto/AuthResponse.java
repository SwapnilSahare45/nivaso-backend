package com.nivaso.nivaso_api.dto;

import com.nivaso.nivaso_api.enums.Gender;
import com.nivaso.nivaso_api.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {

    private String userId;
    private String fullName;
    private String email;
    private Gender gender;
    private Role role;
    private String token;
    private String message;

}
