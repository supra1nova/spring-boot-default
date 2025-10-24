package com.demohierarchicalbbs.bbs.model;

import com.demohierarchicalbbs.common.PageDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class BbsSearchDto extends PageDto {
    private String searchTitle;
    private String searchName;
}
