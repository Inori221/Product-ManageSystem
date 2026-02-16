<%@ page contentType="text/html; charset=UTF-8"%>

<h2>削除確認</h2>

<p>本当に削除しますか？</p>

<form action="<%=request.getContextPath()%>/delete" method="post">
    <input type="hidden" name="id" value="<%=request.getAttribute("id")%>">
    <input type="submit" value="はい">
</form>

<a href="<%=request.getContextPath()%>/products">
    <button type="button">いいえ</button>
</a>