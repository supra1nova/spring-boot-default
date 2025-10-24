package com.demoauth.member.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MemberDto {
    private Integer memberIdx;
    private String memberId;
    private String memberPassword;
    private String memberName;
    private String memberEmail;

    private String createId;
    private String createName;
    private String createDate;
    private String modifyId;
    private String modifyName;
    private String modifyDate;

    public MemberVo toEntity() {
        MemberVo memberVo = new MemberVo();
        memberVo.setMemberIdx(memberIdx);
        memberVo.setMemberId(memberId);
        memberVo.setMemberPassword(memberPassword);
        memberVo.setMemberName(memberName);
        memberVo.setMemberEmail(memberEmail);
        memberVo.setCreateId(createId);
        memberVo.setCreateName(createName);
        memberVo.setModifyId(modifyId);
        memberVo.setModifyName(modifyName);

        return memberVo;
    }

    @Getter
    @Setter
    public static class MemberVo {
        private Integer memberIdx;
        private String memberId;
        private String memberPassword;
        private String memberName;
        private String memberEmail;

        private String createId;
        private String createName;
        private String createDate;
        private String modifyId;
        private String modifyName;
        private String modifyDate;
    }
}
