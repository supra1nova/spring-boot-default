<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
        <h2>View</h2>
    </div>

    <table>
        <colgroup>
            <col style="width: 200px">
            <col>
        </colgroup>
        <tbody>
        <tr>
            <th>Id</th>
            <td>${info.memberId}</td>
        </tr>
        <tr>
            <th>Name</th>
            <td>${info.memberName}</td>
        </tr>
        <tr>
            <th>Email</th>
            <td>${info.memberEmail}</td>
        </tr>
        </tbody>
    </table>

    <div style="text-align: center;padding: 10px">
        <button type="button" onclick="location.href='/member/list'">List</button>
        <button type="button" onclick="location.href='/member/update/${info.memberId}'">Update</button>
        <button type="button" onclick="fnDelete(${info.memberId})">Delete</button>
    </div>
</div>
<form id="deleteForm" method="post" action="/member/delete">
    <input type="hidden" name="memberId">
</form>
<script>
    function fnDelete(memberId) {
        $('#deleteForm input[name=memberId]').val(memberId);
        $('#deleteForm').submit();
    }
</script>
</body>
</html>
