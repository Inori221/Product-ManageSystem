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

		String sql = "SELECT p.id, p.name, p.price, p.stock, p.category_id, c.name AS category " +
		             "FROM products p " +
		             "JOIN categories c ON p.category_id = c.id";

		try (Connection con = DBUtil.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Map<String, Object> map = new HashMap<>();

				map.put("id", rs.getInt("id"));
				map.put("name", rs.getString("name"));
				map.put("price", rs.getInt("price"));
				map.put("stock", rs.getInt("stock"));
				map.put("category", rs.getString("category"));
				map.put("category_id", rs.getInt("category_id")); // ★編集用に追加

				list.add(map);
			}
		}

		return list;
	}

	// ==========================
	// 商品1件取得（編集用）
	// ==========================
	public Map<String, Object> findById(int id) throws Exception {

		Map<String, Object> map = new HashMap<>();

		String sql = "SELECT * FROM products WHERE id = ?";

		try (Connection con = DBUtil.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {
					map.put("id", rs.getInt("id"));
					map.put("name", rs.getString("name"));
					map.put("price", rs.getInt("price"));
					map.put("stock", rs.getInt("stock"));
					map.put("category_id", rs.getInt("category_id"));
				}
			}
		}

		return map;
	}

	// ==========================
	// 商品更新（編集保存）
	// ==========================
	public boolean update(int id, String name, int price, int stock, int categoryId) throws Exception {

		String sql = "UPDATE products SET name=?, price=?, stock=?, category_id=? WHERE id=?";

		try (Connection con = DBUtil.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);
			ps.setInt(2, price);
			ps.setInt(3, stock);
			ps.setInt(4, categoryId);
			ps.setInt(5, id);

			int result = ps.executeUpdate();

			return result > 0; // 更新成功ならtrue
		}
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

			return result > 0;
		}
	}
}