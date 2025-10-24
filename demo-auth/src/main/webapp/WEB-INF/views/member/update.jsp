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
        <h2>Update</h2>
    </div>

    <form method="post" action="/member/update">
        <input type="hidden" name="memberId" value="${info.memberId}">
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
                <th>Password</th>
                <td><input type="password" name="memberPassword" value=""></td>
            </tr>
            <tr>
                <th>Name</th>
                <td><input type="text" name="memberName" value="${info.memberName}"></td>
            </tr>
            <tr>
                <th>Email</th>
                <td><input type="text" name="memberEmail" value="${info.memberEmail}"></td>
            </tr>
            </tbody>
        </table>

        <div style="text-align: center;padding: 10px">
            <button type="submit">Save</button>
            <button type="button" onclick="history.back()">Back</button>
        </div>
    </form>
</div>
</body>
</html>
