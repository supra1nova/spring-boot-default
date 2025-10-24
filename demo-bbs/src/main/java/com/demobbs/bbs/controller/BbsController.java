package com.demobbs.bbs.controller;

import com.demobbs.bbs.model.BbsDto;
import com.demobbs.bbs.model.BbsSearchDto;
import com.demobbs.bbs.service.BbsService;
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
        searchDto.setUrl(request);
        int listCount = bbsService.selectBbsListCount(searchDto);
        searchDto.setListCount(listCount);
        searchDto.calcPageInfo();
        List<BbsDto> list = bbsService.selectBbsList(searchDto);
        model.addAttribute("list", list);
        model.addAttribute("pagination", searchDto);
        return "bbs/list";
    }


    @GetMapping("/add")
    public String add() {
        return "bbs/add";
    }

    @PostMapping("/add")
    public String addProc(@ModelAttribute BbsDto bbsDto) {
        bbsService.insertBbs(bbsDto);
        return "redirect:/bbs/view/" + bbsDto.getBbsIdx();
    }

    @GetMapping("/view/{bbsIdx}")
    public String view(@PathVariable("bbsIdx") Integer bbsIdx, Model model) {
        BbsDto bbsDto = bbsService.selectBbs(bbsIdx);
        bbsDto.setBbsContent(bbsDto.getBbsContent().replaceAll("\r\n|\r|\n", "<br>"));
        model.addAttribute("info", bbsDto);
        return "bbs/view";
    }

    @GetMapping("/update/{bbsIdx}")
    public String update(@PathVariable("bbsIdx") Integer bbsIdx, Model model) {
        BbsDto bbsDto = bbsService.selectBbs(bbsIdx);
        model.addAttribute("info", bbsDto);
        return "list";
    }

    @PostMapping("/update")
    public String updateProc(@ModelAttribute BbsDto bbsDto) {
        bbsService.updateBbs(bbsDto);
        return "redirect:/bbs/view/" + bbsDto.getBbsIdx();
    }

    @PostMapping("/delete")
    public String deleteProc(@ModelAttribute BbsDto bbsDto) {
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
