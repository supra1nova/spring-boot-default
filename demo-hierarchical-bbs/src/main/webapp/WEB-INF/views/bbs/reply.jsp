<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<% pageContext.setAttribute("LF", "\n"); %>

<html>
<head>
    <title>Title</title>
    <link href="/css/style.css" rel="stylesheet">
    <script src="/js/libs/jquery-3.7.0.min.js"></script>
</head>
<body>
<div class="container">
    <div>
        <h2>Reply</h2>
    </div>

    <form method="post" action="/bbs/reply">
        <input type="hidden" name="bbsGroup" value="${info.bbsGroup}">
        <input type="hidden" name="bbsOrder" value="${info.bbsOrder}">
        <input type="hidden" name="bbsDepth" value="${info.bbsDepth}">
        <table>
            <colgroup>
                <col style="width: 200px">
                <col>
            </colgroup>
            <tbody>
            <tr>
                <th>Title</th>
                <td><input type="text" name="bbsTitle" value="Re: ${info.bbsTitle}"
                           style="width: 100%"></td>
            </tr>
            <tr>
                <th>Content</th>
                <td>
                    <textarea name="bbsContent" rows="10" style="width: 100%">
                        ${LF}${LF}-------Original Message-------${LF}${info.bbsContent}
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
