package com.demohierarchicalbbs.common;

import com.demohierarchicalbbs.utils.Pagination;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Getter
@Setter
@ToString
public class PageDto {
    protected Pagination pagination = new Pagination();

    public Pagination getPagination() {
        pagination.calcPageInfo();
        return this.pagination;
    }

    public Integer getPage() {
        return pagination.getPage();
    }

    public void setPage(Integer page) {
        if (page < 1) page = 1;
        pagination.setPage(page);
    }

    public void setPage(String pageNo) {
        int page = 1;
        if (pageNo != null) {
            try {
                page = Integer.parseInt(pageNo);
            } catch (NumberFormatException e) {
                log.error("page NumberFormatException");
            }
        }
        pagination.setPage(page);
    }

    public void setListCount(int listCount) {
        pagination.setListCount(listCount);
    }
}
