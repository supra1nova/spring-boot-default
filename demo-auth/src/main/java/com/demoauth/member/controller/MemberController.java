package com.demoauth.member.controller;

import com.demoauth.member.model.MemberDto;
import com.demoauth.member.model.MemberSearchDto;
import com.demoauth.member.service.MemberService;
import com.demoauth.utils.CommonUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {
    private final MemberService memberService;

    @GetMapping({"", "/"})
    public String index() {
        return "redirect:/member/list";
    }

    @GetMapping("/list")
    public String list(@ModelAttribute("searchInfo") MemberSearchDto searchDto, HttpServletRequest request, Model model) {
        int listCount = memberService.selectMemberListCount(searchDto);
        searchDto.setListCount(listCount);
        List<MemberDto> list = memberService.selectMemberList(searchDto);
        model.addAttribute("list", list);
        model.addAttribute("pagination", searchDto.getPagination());
        return "member/list";
    }

    @GetMapping("/add")
    public String add() {
        return "member/add";
    }

    @PostMapping("/add")
    public String addProc(@ModelAttribute MemberDto memberDto) {
        memberService.insertMember(memberDto);
        return "redirect:/member/view/" + memberDto.getMemberId();
    }

    @GetMapping("/view/{memberId}")
    public String view(@PathVariable("memberId") String memberId, Model model) {
        MemberDto memberDto = memberService.selectMember(memberId);
        model.addAttribute("info", memberDto);
        return "member/view";
    }

    @GetMapping("/update/{memberId}")
    public String update(@PathVariable("memberId") String memberId, Model model) {
        MemberDto memberDto = memberService.selectMember(memberId);
        model.addAttribute("info", memberDto);
        return "member/update";
    }

    @PostMapping("/update")
    public String updateProc(@ModelAttribute MemberDto memberDto) {
        memberService.updateMember(memberDto);
        return "redirect:/member/view/" + memberDto.getMemberId();
    }

    @PostMapping("/delete")
    public String deleteProc(@ModelAttribute MemberDto memberDto) {
        memberService.deleteMember(memberDto);
        return "redirect:/member/list";
    }


    // for Test Dummy Data
    @GetMapping("/data")
    public String setDummyData() {
        memberService.insertDummyData();
        return "redirect:/member/list";
    }
}
