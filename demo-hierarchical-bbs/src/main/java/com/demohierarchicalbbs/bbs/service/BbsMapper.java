package com.demohierarchicalbbs.bbs.service;

import com.demohierarchicalbbs.bbs.model.BbsDto;
import com.demohierarchicalbbs.bbs.model.BbsSearchDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BbsMapper {
    int selectBbsListCount(BbsSearchDto searchDto);

    List<BbsDto> selectBbsList(BbsSearchDto searchDto);

    BbsDto selectBbs(Integer bbsIdx);

    void insertBbs(BbsDto.BbsVo entity);

    void updateBbs(BbsDto.BbsVo entity);

    void deleteBbs(BbsDto.BbsVo entity);

    void updateBbsReplyOrder(BbsDto bbsDto);

    void insertBbsReply(BbsDto.BbsVo entity);
}
