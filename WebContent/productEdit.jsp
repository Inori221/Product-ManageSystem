<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*"%>
<%
Map<String, Object> product = (Map<String, Object>) request.getAttribute("product");
List<Map<String, Object>> categories = (List<Map<String, Object>>) request.getAttribute("categories");
String errorMsg = (String) request.getAttribute("errorMsg");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品編集</title>
</head>
<body>
	<h2>商品編集</h2>

	<%
	if (errorMsg != null) {
	%>
	<p style="color: red;"><%=errorMsg%></p>
	<%
	}
	%>

	<form action="<%=request.getContextPath()%>/product/edit"
		method="post">
		<!-- 商品IDはhiddenで送信 -->
		<input type="hidden" name="id" value="<%=product.get("id")%>">

		<p>
			<label>商品名:</label><br> <input type="text" name="name"
				value="<%=product.get("name")%>">
		</p>

		<p>
			<label>価格:</label><br> <input type="number" name="price"
				value="<%=product.get("price")%>" min="0">
		</p>

		<p>
			<label>在庫数:</label><br> <input type="number" name="stock"
				value="<%=product.get("stock")%>" min="0">
		</p>

		<p>
			<label>カテゴリ:</label><br> <select name="category_id">
				<%
				for (Map<String, Object> category : categories) {
					int catId = (int) category.get("id");
					String catName = (String) category.get("name");
					int selectedId = (int) product.get("category_id");
				%>
				<option value="<%=catId%>"
					<%=(catId == selectedId) ? "selected" : ""%>>
					<%=catName%>
				</option>
				<%
				}
				%>
			</select>
		</p>

		<p>
			<button type="submit">保存</button>
			<a href="<%= request.getContextPath() %>/products">
				<button type="button">キャンセル</button>
			</a>
		</p>
	</form>
</body>
</html>