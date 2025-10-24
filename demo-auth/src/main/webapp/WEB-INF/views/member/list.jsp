<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
    <link href="/css/style.css" rel="stylesheet">
    <script src="/js/libs/jquery-3.7.0.min.js"></script>
</head>
<body>
<div class="container">
    <div style="text-align: right">
        <a href="/auth/logout">Logout</a>
    </div>
    <div>
        <h2>List</h2>
    </div>

    <div style="border: 1px solid #ddd">
        <div>
            <h3>Search Form</h3>
        </div>
        <form id="searchForm" method="get" action="/member/list" autocomplete="off">
            <table>
                <tr>
                    <th>Id</th>
                    <td><input type="text" name="searchMemberId"
                               value="${searchInfo.searchMemberId}"></td>
                    <th>Name</th>
                    <td><input type="text" name="searchMemberName"
                               value="${searchInfo.searchMemberName}"></td>
                </tr>
            </table>
            <div style="text-align: right;padding: 10px">
                <button type="submit">Search</button>
                <button type="button" onclick="fnReset()">Reset</button>
            </div>
        </form>
    </div>

    <table>
        <colgroup>
            <col style="width: 150px">
            <col>
            <col>
            <col>
        </colgroup>
        <thead>
        <tr>
            <th>No</th>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
        </tr>
        </thead>
        <tbody>
        <c:if test="${!empty list}">
            <c:forEach var="item" items="${list}">
                <tr>
                    <td>${item.memberIdx}</td>
                    <td><a href="/member/view/${item.memberId}">${item.memberId}</a></td>
                    <td>${item.memberName}</td>
                    <td>${item.memberEmail}</td>
                </tr>
            </c:forEach>
        </c:if>
        <c:if test="${empty list}">
            <tr>
                <td colspan="4">Empty list</td>
            </tr>
        </c:if>
        </tbody>
    </table>

    <div class="pagination">
        <ul>
            <c:if test="${pagination.first}">
                <li>
                    <a href="${pagination.url}${pagination.urlParams}=1">First</a>
                </li>
            </c:if>
            <c:if test="${pagination.prev}">
                <li>
                    <a href="${pagination.url}${pagination.urlParams}=${pagination.blockStartPage - pagination.blockSize}">Prev</a>
                </li>
            </c:if>

            <c:forEach var="idx" begin="${pagination.blockStartPage}"
                       end="${pagination.blockEndPage}">
                <c:if test="${idx != pagination.page}">
                    <li>
                        <a href="${pagination.url}${pagination.urlParams}=${idx}">${idx}</a>
                    </li>
                </c:if>
                <c:if test="${idx == pagination.page}">
                    <li>
                            ${idx}
                    </li>
                </c:if>
            </c:forEach>

            <c:if test="${pagination.next}">
                <li>
                    <a href="${pagination.url}${pagination.urlParams}=${pagination.blockEndPage + 1}">Next</a>
                </li>
            </c:if>
            <c:if test="${pagination.last}">
                <li>
                    <a href="${pagination.url}${pagination.urlParams}=${pagination.totalPageCount}">Last</a>
                </li>
            </c:if>
        </ul>
    </div>

    <div style="text-align: center;padding: 10px">
        <button type="button" onclick="location.href='/member/add'">Add</button>
    </div>
</div>
<script>
    function fnReset() {
        $('#searchForm input').each(function (k, v) {
            $(v).val('');
        })
    }
</script>
</body>
</html>
