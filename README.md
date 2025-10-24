# Spring Boot Default

## 개요
> Java, Spring Boot 2.7.18, Maven, Mybatis, JSP 환경에서 일반/계층형 게시판 및 로그인 구현을 통한 내용 정리를 목적으로 함.
>
> (편의 상 Database는 H2 memory DB 사용, 멀티 모듈 프로젝트 구조로 생성.)

#### 1. demo-init

* 스프링부트 기본 프로젝트 설정
* Spring Boot 2.7.18, JDK 17, Maven, JSP, Log4jdbc, MyBatis

#### 2. demo-bbs

* 기본형 게시판
* 일반 Pagination

#### 3. demo-hierarchical-bbs

* 계층형 게시판

#### 4. demo-auth

* 회원 관리
* Login/Logout authentication
* Check login using interceptor
* Simply Spring Security
* Encrypt Password using BCryptPasswordEncoder
