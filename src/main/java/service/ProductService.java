package service;

import java.util.List;
import java.util.Map;

import dao.ProductDAO;

public class ProductService {

    private ProductDAO dao = new ProductDAO();

    // ==========================
    // 商品一覧取得
    // ==========================
    public List<Map<String, Object>> getAllProducts() {

        try {
            return dao.findAll();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==========================
    // 商品取得（編集画面）
    // ==========================
    public Map<String, Object> getProductById(int id) {

        if (id <= 0) return null;

        try {
            return dao.findById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==========================
    // 商品登録
    // ==========================
    public boolean insert(String name, int price, int stock, int categoryId) {

        if (name == null || name.isEmpty()) return false;
        if (price < 0 || stock < 0) return false;

        try {
            dao.insert(name, price, stock, categoryId);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

 //　商品一覧取得
    public List<Map<String,Object>> findAll() throws Exception{

        return dao.findAll();

    }

    // ==========================
    // 商品更新
    // ==========================
    public boolean update(int id, String name, int price, int stock, int categoryId) {

        if (id <= 0) return false;
        if (name == null || name.isEmpty()) return false;

        try {
            return dao.update(id, name, price, stock, categoryId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ==========================
    // 商品削除
    // ==========================
    public boolean delete(int id) {

        if (id <= 0) return false;

        try {
            return dao.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}