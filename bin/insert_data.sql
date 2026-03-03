USE productdb;

-- カテゴリデータ
INSERT INTO categories(name) VALUES
('PC'),
('家電'),
('周辺機器');

-- 商品データ
INSERT INTO products(name, price, stock, category_id) VALUES
('Mouse', 3000, 20, 3),
('Laptop', 100000, 10, 1),
('TV', 80000, 5, 2);