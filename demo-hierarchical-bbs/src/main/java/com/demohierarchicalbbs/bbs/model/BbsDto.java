package com.demohierarchicalbbs.bbs.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BbsDto {
    private Integer bbsIdx;
    private String bbsTitle;
    private String bbsContent;

    private Integer bbsGroup;
    private Integer bbsOrder;
    private Integer bbsDepth;

    private String createId;
    private String createName;
    private String createDate;
    private String modifyId;
    private String modifyName;
    private String modifyDate;

    public BbsVo toEntity() {
        BbsVo bbsVo = new BbsVo();
        bbsVo.setBbsIdx(bbsIdx);
        bbsVo.setBbsTitle(bbsTitle);
        bbsVo.setBbsContent(bbsContent);
        bbsVo.setBbsGroup(bbsGroup);
        bbsVo.setBbsOrder(bbsOrder);
        bbsVo.setBbsDepth(bbsDepth);
        bbsVo.setCreateId(createId);
        bbsVo.setCreateName(createName);
        bbsVo.setModifyId(modifyId);
        bbsVo.setModifyName(modifyName);

        return bbsVo;
    }

    @Getter
    @Setter
    public static class BbsVo {
        private Integer bbsIdx;
        private String bbsTitle;
        private String bbsContent;

        private Integer bbsGroup;
        private Integer bbsOrder;
        private Integer bbsDepth;

        private String createId;
        private String createName;
        private String createDate;
        private String modifyId;
        private String modifyName;
        private String modifyDate;
    }
}
