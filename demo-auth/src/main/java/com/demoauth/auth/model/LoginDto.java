package com.demoauth.auth.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDto {
    private String loginId;
    private String loginPw;
}
