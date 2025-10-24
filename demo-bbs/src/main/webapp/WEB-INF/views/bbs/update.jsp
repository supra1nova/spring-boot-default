<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
