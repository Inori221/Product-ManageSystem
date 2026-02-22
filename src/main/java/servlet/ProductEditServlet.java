package servlet;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CategoryDAO;
import dao.ProductDAO;

@WebServlet("/product/edit")
public class ProductEditServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();

    // 編集フォーム表示
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            Map<String, Object> product = productDAO.findById(id);
            List<Map<String, Object>> categories = categoryDAO.findAll();

            request.setAttribute("product", product);
            request.setAttribute("categories", categories);

            request.getRequestDispatcher("/productEdit.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            throw new ServletException("商品IDが不正です", e);
        } catch (Exception e) {
            throw new ServletException("商品編集ページの読み込み中にエラーが発生しました", e);
        }
    }

    // 編集内容保存
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String errorMsg = null;

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            int price = Integer.parseInt(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            int categoryId = Integer.parseInt(request.getParameter("category_id"));

            // バリデーション
            if (name == null || name.isEmpty()) {
                errorMsg = "商品名を入力してください。";
            } else if (price < 0) {
                errorMsg = "価格は0以上にしてください。";
            } else if (stock < 0) {
                errorMsg = "在庫数は0以上にしてください。";
            }

            if (errorMsg != null) {
                Map<String, Object> product = productDAO.findById(id);
                List<Map<String, Object>> categories = categoryDAO.findAll();
                request.setAttribute("product", product);
                request.setAttribute("categories", categories);
                request.setAttribute("errorMsg", errorMsg);
                request.getRequestDispatcher("/productEdit.jsp")
                       .forward(request, response);
                return;
            }

            // DB更新
            productDAO.update(id, name, price, stock, categoryId);

            // 更新後は商品一覧にリダイレクト
            response.sendRedirect(request.getContextPath() + "/products");

        } catch (NumberFormatException e) {
            errorMsg = "入力値が不正です。";
            request.setAttribute("errorMsg", errorMsg);
            request.getRequestDispatcher("/productEdit.jsp")
                   .forward(request, response);
        } catch (Exception e) {
            throw new ServletException("商品更新中にエラーが発生しました", e);
        }
    }
}