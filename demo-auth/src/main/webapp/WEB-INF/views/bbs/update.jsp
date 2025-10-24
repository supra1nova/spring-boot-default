<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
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

    <form method="post" action="/bbs/update">
        <input type="hidden" name="bbsIdx" value="${info.bbsIdx}">
        <table>
            <colgroup>
                <col style="width: 200px">
                <col>
            </colgroup>
            <tbody>
            <tr>
                <th>Title</th>
                <td>
                    <input type="text" name="bbsTitle" value="${info.bbsTitle}" style="width: 100%">
                </td>
            </tr>
            <tr>
                <th>Content</th>
                <td>
                    <textarea name="bbsContent" rows="10" style="width: 100%">
                        ${info.bbsContent}
                    </textarea>
                </td>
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
