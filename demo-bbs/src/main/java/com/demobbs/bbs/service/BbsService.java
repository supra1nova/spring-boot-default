package com.demobbs.bbs.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BbsService {
    private final BbsMapper bbsMapper;
}
