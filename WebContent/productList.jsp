<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*"%>

<h2>商品一覧</h2>
<a href="productRegister.jsp">商品登録</a>

<table border="1">
    <tr>
        <th>商品名</th>
        <th>価格</th>
        <th>在庫</th>
        <th>カテゴリ</th>
        <th>編集</th>
        <th>削除</th>
    </tr>

<%
List<Map<String, Object>> products =
    (List<Map<String, Object>>) request.getAttribute("products");

for (Map<String, Object> p : products) {
%>
    <tr>
        <td><%= p.get("name") %></td>
        <td><%= p.get("price") %></td>
        <td><%= p.get("stock") %></td>
        <td><%= p.get("category") %></td>
        <td>
            <!-- 編集ボタン -->
            <a href="<%= request.getContextPath() %>/product/edit?id=<%= p.get("id") %>">
                <button type="button">編集</button>
            </a>
        </td>
        <td>
            <!-- 削除ボタン -->
            <a href="<%= request.getContextPath() %>/delete?id=<%= p.get("id") %>">
                <button type="button">削除</button>
            </a>
        </td>
    </tr>
<%
}
%>
</table>

<br>

<a href="<%= request.getContextPath() %>/top">
    <button type="button">トップに戻る</button>
</a>