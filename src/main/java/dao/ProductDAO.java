package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import util.DBUtil;

public class ProductDAO {

    // ==========================
    // 商品登録
    // ==========================
    public void insert(String name, int price, int stock, int categoryId) throws Exception {

        String sql = "INSERT INTO products(name, price, stock, category_id) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, categoryId);
            ps.executeUpdate();
        }
    }

    // ==========================
    // 商品一覧取得
    // ==========================
    public List<Map<String, Object>> findAll() throws Exception {

        List<Map<String, Object>> list = new ArrayList<>();

        String sql =
            "SELECT p.id, p.name, p.price, p.stock, c.name AS category " +
            "FROM products p " +
            "JOIN categories c ON p.category_id = c.id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));   // ★追加
                map.put("name", rs.getString("name"));
                map.put("price", rs.getInt("price"));
                map.put("stock", rs.getInt("stock"));
                map.put("category", rs.getString("category"));

                list.add(map);
            }
        }

        return list;
    }

    // ==========================
    // 商品削除
    // ==========================
    public boolean delete(int id) throws Exception {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            return result > 0; // 1件以上削除されたらtrue
        }
    }
}