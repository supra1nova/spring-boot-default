package com.demohierarchicalbbs.bbs.service;

import com.demohierarchicalbbs.bbs.model.BbsDto;
import com.demohierarchicalbbs.bbs.model.BbsSearchDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BbsService {
    private final BbsMapper bbsMapper;

    public int selectBbsListCount(BbsSearchDto searchDto) {
        return bbsMapper.selectBbsListCount(searchDto);
    }

    public List<BbsDto> selectBbsList(BbsSearchDto searchDto) {
        return bbsMapper.selectBbsList(searchDto);
    }

    public BbsDto selectBbs(Integer bbsIdx) {
        return bbsMapper.selectBbs(bbsIdx);
    }

    public void insertBbs(BbsDto bbsDto) {
        setBbsUserInfo(bbsDto);
        BbsDto.BbsVo bbsVo = bbsDto.toEntity();
        bbsMapper.insertBbs(bbsVo);
        bbsDto.setBbsIdx(bbsVo.getBbsIdx());
    }

    public void updateBbs(BbsDto bbsDto) {
        setBbsUserInfo(bbsDto);
        bbsMapper.updateBbs(bbsDto.toEntity());
    }

    public void deleteBbs(BbsDto bbsDto) {
        setBbsUserInfo(bbsDto);
        bbsMapper.deleteBbs(bbsDto.toEntity());
    }

    // reply
    public void insertBbsReply(BbsDto bbsDto) {
        setBbsUserInfo(bbsDto);
        bbsMapper.updateBbsReplyOrder(bbsDto);
        bbsMapper.insertBbsReply(bbsDto.toEntity());
    }

    private void setBbsUserInfo(BbsDto bbsDto) {
        bbsDto.setCreateId("testId");
        bbsDto.setCreateName("testName");
    }

    // for Test Dummy Data
    public void insertDummyData() {
        for (int i = 1; i < 120; i++) {
            BbsDto.BbsVo vo = new BbsDto.BbsVo();
            vo.setBbsIdx(i);
            vo.setBbsTitle("Test Title " + i);
            String content = "Test Content " + i + "<br><br>line peed";
            vo.setBbsContent(content.replaceAll("<br>", "\r\n"));
            vo.setCreateId("testId");
            vo.setCreateName("TestName" + (i / 8 + 1));
            bbsMapper.insertBbs(vo);
        }

        // reply
        BbsDto.BbsVo vo = new BbsDto.BbsVo();
        vo.setBbsIdx(120);
        vo.setBbsTitle("Re: Test Title 119");
        String content = "1234<br><br>-------Original Message-------<br><br>Test Content 119<br><br><br><br>line peed";
        vo.setBbsContent(content.replaceAll("<br>", "\r\n"));
        vo.setBbsGroup(119);
        vo.setBbsOrder(0);
        vo.setBbsDepth(0);
        vo.setCreateId("testId");
        vo.setCreateName("TestName");
        bbsMapper.insertBbsReply(vo);
    }
}
