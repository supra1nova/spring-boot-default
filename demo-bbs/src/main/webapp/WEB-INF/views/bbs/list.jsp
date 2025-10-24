<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
    <style>
        table {
            width: 100%;
            border: 1px solid #444444;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid #444444;
            padding: 10px;
        }

        .container {
            padding: 20px 0;
            width: 1200px;
            margin: 0 auto;
        }
    </style>
</head>
<body>
<div class="container">
    <div>
        <h2>List</h2>
    </div>

    <table>
        <colgroup>
            <col style="width: 150px">
            <col>
            <col style="width: 200px;">
        </colgroup>
        <thead>
        <tr>
            <th>No</th>
            <th>Title</th>
            <th>Writer</th>
        </tr>
        </thead>
        <tbody>
        <c:if test="${!empty list}">
            <c:forEach var="item" items="${list}">
                <tr>
                    <td>${item.bbsIdx}</td>
                    <td><a href="/bbs/view/${item.bbsIdx}">${item.bbsTitle}</a></td>
                    <td>${item.createName}</td>
                </tr>
            </c:forEach>
        </c:if>
        <c:if test="${empty list}">
            <tr>
                <td colspan="3">Empty list</td>
            </tr>
        </c:if>
        </tbody>
    </table>

    <div style="text-align: center;padding: 10px">
        <button type="button" onclick="location.href='/bbs/add'">Add</button>
    </div>
</div>
</body>
</html>
