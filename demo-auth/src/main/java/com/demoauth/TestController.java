package com.demoauth;

import com.demoauth.bbs.service.BbsService;
import com.demoauth.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class TestController {
    private final MemberService memberService;
    private final BbsService bbsService;

    @GetMapping("/data")
    public String generateDummyData() {
        memberService.insertDummyData();
        bbsService.insertDummyData();
        return "redirect:/auth/login";
    }
}
