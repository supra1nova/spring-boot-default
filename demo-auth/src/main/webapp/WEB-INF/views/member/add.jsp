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
        <h2>Add</h2>
    </div>

    <form method="post" action="/member/add">
        <table>
            <colgroup>
                <col style="width: 200px">
                <col>
            </colgroup>
            <tbody>
            <tr>
                <th>Id</th>
                <td><input type="text" name="memberId"></td>
            </tr>
            <tr>
                <th>Password</th>
                <td><input type="password" name="memberPassword"></td>
            </tr>
            <tr>
                <th>Name</th>
                <td><input type="text" name="memberName"></td>
            </tr>
            <tr>
                <th>Email</th>
                <td><input type="text" name="memberEmail"></td>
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
