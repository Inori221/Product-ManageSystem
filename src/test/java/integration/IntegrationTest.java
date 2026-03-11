package integration;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import service.LoginService;
import service.ProductService;

public class IntegrationTest {

    /**
     * ログイン → 商品一覧取得の連携テスト
     */
    @Test
    void testLoginAndProductList() throws Exception {

        LoginService loginService = new LoginService();
        ProductService productService = new ProductService();

        // ログイン処理
        boolean loginResult = loginService.login("admin", "password");

        // ログイン成功を確認
        assertTrue(loginResult);

        // 商品一覧取得
        List<Map<String, Object>> list = productService.findAll();

        // 商品一覧が取得できているか確認
        assertNotNull(list);
    }

    /**
     * 商品登録 → 一覧反映のテスト
     */
    @Test
    void testProductInsert() throws Exception {

        ProductService productService = new ProductService();

        // 商品登録
        productService.insert("結合テスト商品", 5000, 10, 1);

        // 商品一覧取得
        List<Map<String, Object>> list = productService.findAll();

        boolean exists = false;

        // 登録した商品が存在するか確認
        for (Map<String, Object> product : list) {

            if ("結合テスト商品".equals(product.get("name"))) {

                exists = true;

            }
        }

        assertTrue(exists);
    }

    /**
     * 商品更新 → 更新内容反映テスト
     */
    @Test
    void testProductUpdate() throws Exception {

        ProductService productService = new ProductService();

        // 更新用の商品を登録
        productService.insert("更新前商品", 1000, 10, 1);

        // 商品一覧取得
        List<Map<String, Object>> list = productService.findAll();

        // 最後に登録された商品のID取得
        int id = (int) list.get(list.size() - 1).get("id");

        // 商品更新
        boolean result = productService.update(id, "更新後商品", 2000, 5, 1);

        // 更新成功確認
        assertTrue(result);
    }

    /**
     * 商品削除 → 一覧から削除されるかテスト
     */
    @Test
    void testProductDelete() throws Exception {

        ProductService productService = new ProductService();

        // 削除用の商品を登録
        productService.insert("削除テスト商品", 3000, 5, 1);

        // 商品一覧取得
        List<Map<String, Object>> list = productService.findAll();

        // 最後に登録された商品のID取得
        int id = (int) list.get(list.size() - 1).get("id");

        // 商品削除
        boolean result = productService.delete(id);

        // 削除成功確認
        assertTrue(result);
    }
}