package com.demoauth.bbs.service;

import com.demoauth.bbs.model.BbsDto;
import com.demoauth.bbs.model.BbsSearchDto;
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
}
