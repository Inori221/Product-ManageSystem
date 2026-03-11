-- ★追加：カテゴリテーブル
CREATE TABLE categories(
 id INT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(50)
);

-- ★追加：商品テーブル
CREATE TABLE products(
 id INT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(100),
 price INT,
 stock INT,
 category_id INT,
 FOREIGN KEY(category_id) REFERENCES categories(id)
);

-- ★追加：サンプルデータ
INSERT INTO categories(name) VALUES
('食品'),
('家電'),
('本');

INSERT INTO products(name,price,stock,category_id) VALUES
('イチゴ',200,30,1),
('テレビ',50000,5,2),
('呪術廻戦',3000,10,3);