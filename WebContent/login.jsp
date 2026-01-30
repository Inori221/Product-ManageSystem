<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>ログイン</title>
</head>
<body>
<h2>ログイン画面</h2>

<% String error = (String) request.getAttribute("errorMessage"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<form action="login" method="post">
    ユーザID：<input type="text" name="userId"><br>
    パスワード：<input type="password" name="password"><br>
    <input type="submit" value="ログイン">
</form>
</body>
</html>
