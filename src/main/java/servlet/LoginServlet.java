package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId = request.getParameter("userId");
        String password = request.getParameter("password");

        // 仮の認証処理
        if ("admin".equals(userId) && "password".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", userId);
            response.sendRedirect("top");
        } else {
            request.setAttribute("errorMessage", "ユーザIDまたはパスワードが間違っています。");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
