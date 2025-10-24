package com.demoauth.member.service;

import com.demoauth.member.model.MemberDto;
import com.demoauth.member.model.MemberSearchDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberMapper {
    int selectMemberListCount(MemberSearchDto searchDto);

    List<MemberDto> selectMemberList(MemberSearchDto searchDto);

    MemberDto selectMember(String memberId);

    void insertMember(MemberDto.MemberVo memberVo);

    void updateMember(MemberDto.MemberVo memberVo);

    void deleteMember(MemberDto.MemberVo memberVo);
}
