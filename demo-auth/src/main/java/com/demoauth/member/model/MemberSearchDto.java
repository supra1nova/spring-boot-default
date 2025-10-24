package com.demoauth.member.model;

import com.demoauth.common.PageDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class MemberSearchDto extends PageDto {
    private String searchMemberId;
    private String searchMemberName;
}
