<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>トップ画面</title>
</head>
<body>

	<h2>トップ画面</h2>

	<ul>
		<li><a href="<%=request.getContextPath()%>/products"> 商品一覧
		</a></li>

		<li><a href="<%=request.getContextPath()%>/logout"> ログアウト </a></li>
	</ul>

</body>
</html>