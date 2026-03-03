package service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ProductServiceTest {

    @Test
    void 商品登録正常() {
        ProductService service = new ProductService();
        assertTrue(service.insert("Test商品", 1000, 5, 1));
    }

    @Test
    void 商品名空エラー() {
        ProductService service = new ProductService();
        assertFalse(service.insert("", 1000, 5, 1));
    }

    @Test
    void 商品削除異常() {
        ProductService service = new ProductService();
        assertFalse(service.delete(-1));
    }

    @Test
    void 商品更新異常() {
        ProductService service = new ProductService();
        assertFalse(service.update(0, "", 1000, 5, 1));
    }
}