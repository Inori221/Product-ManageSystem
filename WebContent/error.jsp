<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>エラー</title>
</head>
<body>
<h2>エラー</h2>

<p style="color:red;">
    <%= request.getAttribute("errorMessage") %>
</p>

<a href="login.jsp">ログイン画面へ戻る</a>
</body>
</html>
