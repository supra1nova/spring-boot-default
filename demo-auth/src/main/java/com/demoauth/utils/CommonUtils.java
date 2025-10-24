package com.demoauth.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class CommonUtils {
    /**
     * HttpServletRequest 객체를 직접 얻습니다.
     *
     * @return HttpServletRequest
     */
    public static HttpServletRequest getRequest() {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        return attr.getRequest();
    }

    /**
     * HttpSession 객체를 직접 얻습니다.
     *
     * @return HttpSession
     */
    public static HttpSession getSession() {
        return getRequest().getSession();
    }

    /**
     * HttpSession 객체에 저장된 유저 정보 존재 여부를 확인합니다.
     *
     * @return boolean
     */
    public static boolean isLogin() {
        HttpSession session = getSession();
        return StringUtils.isNotBlank(StringUtils.defaultString((String) session.getAttribute("memberId")));
    }
}
