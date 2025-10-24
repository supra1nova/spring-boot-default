package com.demobbs.bbs.controller;

import com.demobbs.bbs.service.BbsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class BbsController {
    private final BbsService bbsService;
}
