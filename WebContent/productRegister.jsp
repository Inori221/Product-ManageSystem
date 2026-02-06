<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="dao.CategoryDAO,java.util.*"%>

<h2>商品登録</h2>

<%
if (request.getAttribute("error") != null) {
%>
<p style="color: red"><%=request.getAttribute("error")%></p>
<%
}
%>

<form action="product/register" method="post">
	商品名：<input type="text" name="name"><br>
	価格：<input type="number" name="price"><br>
	在庫：<input type="number" name="stock"><br>
	カテゴリ： <select name="category">
		<%
		CategoryDAO dao = new CategoryDAO();
		for (Map<String, Object> c : dao.findAll()) {
		%>
		<option value="<%=c.get("id")%>">
			<%=c.get("name")%>
		</option>
		<%
		}
		%>
		<!-- 登録ボタン -->
	</select><br> <input type="submit" value="登録">

	<!-- 商品一覧に戻るボタン -->
	<a href="<%= request.getContextPath() %>/products">
		<button type="button">商品一覧に戻る</button>
		</a>
</form>
