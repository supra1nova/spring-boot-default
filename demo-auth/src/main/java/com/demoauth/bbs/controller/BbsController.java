package com.demoauth.bbs.controller;

import com.demoauth.bbs.model.BbsDto;
import com.demoauth.bbs.model.BbsSearchDto;
import com.demoauth.bbs.service.BbsService;
import com.demoauth.utils.CommonUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/bbs")
public class BbsController {
    private final BbsService bbsService;

    @GetMapping({"", "/"})
    public String index() {
        return "redirect:/bbs/list";
    }

    @GetMapping("/list")
    public String list(@ModelAttribute("searchInfo") BbsSearchDto searchDto, HttpServletRequest request, Model model) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        int listCount = bbsService.selectBbsListCount(searchDto);
        searchDto.setListCount(listCount);
        List<BbsDto> list = bbsService.selectBbsList(searchDto);
        model.addAttribute("list", list);
        model.addAttribute("pagination", searchDto.getPagination());
        return "bbs/list";
    }


    @GetMapping("/add")
    public String add() {
        return "bbs/add";
    }

    @PostMapping("/add")
    public String addProc(@ModelAttribute BbsDto bbsDto) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        bbsService.insertBbs(bbsDto);
        return "redirect:/bbs/view/" + bbsDto.getBbsIdx();
    }

    @GetMapping("/view/{bbsIdx}")
    public String view(@PathVariable("bbsIdx") Integer bbsIdx, Model model) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        BbsDto bbsDto = bbsService.selectBbs(bbsIdx);
        bbsDto.setBbsContent(bbsDto.getBbsContent().replaceAll("\r\n|\r|\n", "<br>"));
        model.addAttribute("info", bbsDto);
        return "bbs/view";
    }

    @GetMapping("/update/{bbsIdx}")
    public String update(@PathVariable("bbsIdx") Integer bbsIdx, Model model) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        BbsDto bbsDto = bbsService.selectBbs(bbsIdx);
        model.addAttribute("info", bbsDto);
        return "list";
    }

    @PostMapping("/update")
    public String updateProc(@ModelAttribute BbsDto bbsDto) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        bbsService.updateBbs(bbsDto);
        return "redirect:/bbs/view/" + bbsDto.getBbsIdx();
    }

    @PostMapping("/delete")
    public String deleteProc(@ModelAttribute BbsDto bbsDto) {
        if (!CommonUtils.isLogin()) {
            return "redirect:/auth/login";
        }
        bbsService.deleteBbs(bbsDto);
        return "redirect:/bbs/list";
    }


    // for Test Dummy Data
    @GetMapping("/data")
    public String setDummyData() {
        bbsService.insertDummyData();
        return "redirect:/bbs/list";
    }
}
