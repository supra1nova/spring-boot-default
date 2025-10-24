<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link href="/css/style.css" rel="stylesheet">
    <script src="/js/libs/jquery-3.7.0.min.js"></script>
</head>
<body>
<div class="container">
    <div>
        <h2>Login</h2>
    </div>

    <form method="post" action="/auth/login">
        <table>
            <colgroup>
                <col style="width: 200px">
                <col>
            </colgroup>
            <tbody>
            <tr>
                <th>Id</th>
                <td><input type="text" name="loginId"></td>
            </tr>
            <tr>
                <th>Password</th>
                <td><input type="password" name="loginPw"></td>
            </tr>
            </tbody>
        </table>

        <div style="text-align: center;padding: 10px">
            <button type="submit">Login</button>
        </div>
    </form>
</div>
</body>
</html>
