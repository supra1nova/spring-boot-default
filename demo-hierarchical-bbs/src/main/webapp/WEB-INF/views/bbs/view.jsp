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
        <h2>View</h2>
    </div>

    <table>
        <colgroup>
            <col style="width: 200px">
            <col>
        </colgroup>
        <tbody>
        <tr>
            <th>Title</th>
            <td>${info.bbsTitle}</td>
        </tr>
        <tr>
            <th>Content</th>
            <td>${info.bbsContent}</td>
        </tr>
        </tbody>
    </table>

    <div style="text-align: center;padding: 10px">
        <button type="button" onclick="location.href='/bbs/list'">List</button>
        <button type="button" onclick="location.href='/bbs/update/${info.bbsIdx}'">Update</button>
        <button type="button" onclick="fnDelete(${info.bbsIdx})">Delete</button>
        <button type="button" onclick="location.href='/bbs/reply/${info.bbsIdx}'">Reply</button>
    </div>
</div>
<form id="deleteForm" method="post" action="/bbs/delete">
    <input type="hidden" name="bbsIdx">
</form>
<script>
    function fnDelete(bbsIdx) {
        $('#deleteForm input[name=bbsIdx]').val(bbsIdx);
        $('#deleteForm').submit();
    }
</script>
</body>
</html>
