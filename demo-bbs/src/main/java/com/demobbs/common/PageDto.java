package com.demobbs.common;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@Getter
@Setter
@ToString
public class PageDto {
    /**
     * 현재 페이지 번호
     */
    private int page = 1;
    /**
     * 총 게시글 수
     */
    private int listCount = 0;
    /**
     * 한 페이지 당 표시 게시글 수
     */
    private int listLimit = 10;
    /**
     * 총 페이지 수
     */
    private int totalPageCount = 0;
    /**
     * 페이지네이션 블록에 보일 페이지 수
     */
    private int blockSize = 10;
    /**
     * 현재 페이지 블록 시작 페이지 번호
     */
    private int blockStartPage = 1;
    /**
     * 현재 페이지 블록 끝 페이지 번호
     */
    private int blockEndPage = 1;

    /**
     * 첫 페이지 버튼 플래그
     */
    private boolean first = false;
    /**
     * 이전 블록 버튼 플래그
     */
    private boolean prev = false;
    /**
     * 다음 블록 버튼 플래그
     */
    private boolean next = false;
    /**
     * 마지막 페이지 버튼 플래그
     */
    private boolean last = false;

    /**
     * 페이지네이션 path
     */
    private String url;
    /**
     * 페이지네이션 QueryString
     */
    private String urlParams;

    /**
     * limit offset 용
     */
    private int startRow = 0;

    public Integer getPage() {
        return this.page;
    }

    public void setPage(Integer page) {
        if (page < 1) page = 1;
        this.page = page;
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
        this.page = page;
    }

    public void setUrl(HttpServletRequest request) {
        setUrl(request.getRequestURI(), request.getQueryString());
    }

    public void setUrl(String url, String urlParams) {
        this.url = url;
        setUrlParams(urlParams);
    }

    public void setUrlParams(String urlParams) {
        String pageRegEx = "([&])?page=[0-9]*";
        String urlParamsWithoutPage = null;

        if (StringUtils.isNotBlank(urlParams)) {
            urlParamsWithoutPage = urlParams.replaceAll(pageRegEx, "");
        }

        if (StringUtils.isNotBlank(urlParamsWithoutPage)) {
            urlParams = "?" + urlParamsWithoutPage + "&amp;page";
        } else {
            urlParams = "?page";
        }
        this.urlParams = urlParams;
    }

    public void calcPageInfo() {
        this.startRow = (page * listLimit) - (listLimit - 1) - 1;
        if (this.startRow < 0) this.startRow = 0;

        //전체 페이지수
        this.totalPageCount = (int) Math.ceil(listCount / (double) listLimit);
        if (this.totalPageCount <= 0) {
            this.totalPageCount = 1;
        }

        //블록 시작 페이지
        this.blockStartPage = ((page - 1) / this.blockSize) * this.blockSize + 1;
        //블록 끝 페이지
        this.blockEndPage = ((page - 1) / this.blockSize) * this.blockSize + this.blockSize;
        if (this.listCount < 1) {
            this.blockStartPage = 1;
            this.blockEndPage = 1;
        }

        if (this.listCount > 0) {
            //처음페이지 버튼 상태
            this.first = page != 1;

            //이전블록 버튼 상태
            this.prev = this.blockSize <= this.blockStartPage;

            //다음블록 버튼 상태
            this.next = this.blockEndPage <= this.totalPageCount;
            if (this.blockEndPage > this.totalPageCount) {
                this.blockEndPage = this.totalPageCount;
            }

            //마지막페이지 버튼 상태
            this.last = page != totalPageCount;
        }
    }
}
