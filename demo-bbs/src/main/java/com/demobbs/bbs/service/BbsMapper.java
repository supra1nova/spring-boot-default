package com.demobbs.bbs.service;

import com.demobbs.bbs.model.BbsDto;
import com.demobbs.bbs.model.BbsSearchDto;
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
