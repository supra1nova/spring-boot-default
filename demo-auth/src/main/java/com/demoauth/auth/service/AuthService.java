package com.demoauth.auth.service;

import com.demoauth.auth.model.LoginDto;
import com.demoauth.member.model.MemberDto;
import com.demoauth.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final MemberService memberService;
    private final PasswordEncoder passwordEncoder;

    public boolean processLogin(LoginDto loginDto, HttpServletRequest request) {
        MemberDto memberInfo = memberService.selectMember(loginDto.getLoginId());
        if (memberInfo == null) {
            log.warn("Member not found");
            return false;
        }

        if (!isMatchPassword(memberInfo.getMemberPassword(), loginDto.getLoginPw())) {
            log.warn("Password incorrect");
            return false;
        }

        HttpSession session = request.getSession();
        session.setAttribute("memberId", memberInfo.getMemberId());
        session.setAttribute("memberName", memberInfo.getMemberName());
        session.setAttribute("memberEmail", memberInfo.getMemberEmail());

        return true;
    }

    public void processLogout(HttpSession session) {
        session.invalidate();
    }

    private boolean isMatchPassword(String encodedPassword, String rawPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
        //return StringUtils.equals(pw1, pw2);
    }
}
