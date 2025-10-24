package com.demoauth.member.service;

import com.demoauth.member.model.MemberDto;
import com.demoauth.member.model.MemberSearchDto;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberMapper memberMapper;
    private final PasswordEncoder passwordEncoder;

    public int selectMemberListCount(MemberSearchDto searchDto) {
        return memberMapper.selectMemberListCount(searchDto);
    }

    public List<MemberDto> selectMemberList(MemberSearchDto searchDto) {
        return memberMapper.selectMemberList(searchDto);
    }

    public MemberDto selectMember(String memberId) {
        return memberMapper.selectMember(memberId);
    }

    public void insertMember(MemberDto memberDto) {
        setMemberInfo(memberDto);
        memberDto.setMemberPassword(passwordEncoder.encode(memberDto.getMemberPassword()));
        memberMapper.insertMember(memberDto.toEntity());
    }

    public void updateMember(MemberDto memberDto) {
        setMemberInfo(memberDto);
        if (StringUtils.isNotBlank(memberDto.getMemberPassword())) {
            memberDto.setMemberPassword(passwordEncoder.encode(memberDto.getMemberPassword()));
        }
        memberMapper.updateMember(memberDto.toEntity());
    }

    public void deleteMember(MemberDto memberDto) {
        setMemberInfo(memberDto);
        memberMapper.deleteMember(memberDto.toEntity());
    }

    private void setMemberInfo(MemberDto memberDto) {
        memberDto.setCreateId("testId");
        memberDto.setCreateName("testName");
    }

    public void insertDummyData() {
        for (int i = 1; i < 12; i++) {
            MemberDto.MemberVo vo = new MemberDto.MemberVo();
            vo.setMemberIdx(i);
            vo.setMemberId("test" + i);
            vo.setMemberPassword(passwordEncoder.encode("1234"));
            vo.setMemberName("TestName" + i);
            vo.setMemberEmail("test" + i + "@test.com");
            memberMapper.insertMember(vo);
        }
    }
}
