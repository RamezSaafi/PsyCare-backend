package com.proxym_it.healthcarecenter.Controllers;

import com.proxym_it.healthcarecenter.Util.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequest {
    private String fullName;
    private String email;
    private String phoneNum;
    private String password;
    private String role;
    private byte[] profilePic;
}
