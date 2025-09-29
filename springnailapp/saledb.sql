-- TẮT KIỂM TRA KHÓA NGOẠI
SET FOREIGN_KEY_CHECKS = 0;

-- XÓA BẢNG NẾU TỒN TẠI
DROP TABLE IF EXISTS order_detail;
DROP TABLE IF EXISTS comment;
DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS sale_order;
DROP TABLE IF EXISTS user;
DROP TABLE IF EXISTS category;

-- BẬT LẠI KIỂM TRA KHÓA NGOẠI
SET FOREIGN_KEY_CHECKS = 1;

-- TẠO BẢNG
CREATE TABLE category (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(45) NOT NULL,
  description VARCHAR(255)
);

CREATE TABLE user (
  id INT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(45) NOT NULL,
  last_name VARCHAR(45) NOT NULL,
  email VARCHAR(45) NOT NULL UNIQUE,
  phone VARCHAR(45) NOT NULL UNIQUE,
  username VARCHAR(45) NOT NULL,
  password VARCHAR(100) NOT NULL,
  active BIT DEFAULT b'1',
  user_role VARCHAR(10) NOT NULL,
  avatar VARCHAR(100)
);

CREATE TABLE product (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50) NOT NULL,
  description VARCHAR(255),
  price DECIMAL(10,0) DEFAULT 0,
  manufacturer VARCHAR(50),
  image VARCHAR(200),
  created_date DATETIME,
  active BIT DEFAULT b'1',
  category_id INT NOT NULL,
  FOREIGN KEY (category_id) REFERENCES category(id)
);

CREATE TABLE comment (
  id INT AUTO_INCREMENT PRIMARY KEY,
  content VARCHAR(255) NOT NULL,
  product_id INT,
  user_id INT,
  created_date DATETIME,
  FOREIGN KEY (product_id) REFERENCES product(id),
  FOREIGN KEY (user_id) REFERENCES user(id)
);

CREATE TABLE sale_order (
  id INT AUTO_INCREMENT PRIMARY KEY,
  created_date DATETIME NOT NULL,
  address VARCHAR(255),
  status VARCHAR(50),
  user_id INT,
  FOREIGN KEY (user_id) REFERENCES user(id)
);

CREATE TABLE order_detail (
  id INT AUTO_INCREMENT PRIMARY KEY,
  order_id INT NOT NULL,
  product_id INT NOT NULL,
  unit_price DECIMAL(10,0) DEFAULT 0,
  quantity INT DEFAULT 0,
  FOREIGN KEY (order_id) REFERENCES sale_order(id),
  FOREIGN KEY (product_id) REFERENCES product(id)
);

-- THÊM DỮ LIỆU CATEGORY
INSERT INTO category (name, description) VALUES
('NailBox', 'Các sản phẩm móng giả trang trí sẵn'),
('Kit làm móng tay', 'Thiết bị hỗ trợ làm móng như máy hơ gel, máy mài móng'),
('Sơn Móng', 'Các loại sơn gel, sơn thường với màu sắc đa dạng'),
('Phụ kiện nail', 'Đá đính, sticker, cọ vẽ, dụng cụ trang trí móng');

-- THÊM DỮ LIỆU USER
INSERT INTO user (first_name, last_name, email, phone, username, password, active, user_role, avatar) VALUES
('Trang', 'Le', 'trangle@gmail.com', '0909345678', 'trangle', '$2a$10$abcxyz', b'1', 'ADMIN', NULL),
('Minh', 'Pham', 'minhp@gmail.com', '0934567890', 'minhp', '$2a$10$abcxyz', b'1', 'STAFF', NULL),
('Hoa', 'Dang', 'hoadang@gmail.com', '0909123123', 'hoadang', '$2a$10$abcxyz', b'1', 'CUSTOMER', NULL),
('Quang', 'Vo', 'quangvo@gmail.com', '0909988776', 'quangvo', '$2a$10$abcxyz', b'1', 'CUSTOMER', NULL),
('Thao', 'Nguyen', 'thaon@gmail.com', '0977886655', 'thaonguyen', '$2a$10$abcxyz', b'1', 'STAFF', NULL),
('Khanh', 'Do', 'khanhdo@gmail.com', '0911998877', 'khanhdo', '$2a$10$abcxyz', b'1', 'STAFF', NULL),
('Vy', 'Tran', 'vytran@gmail.com', '0922334455', 'vytran', '$2a$10$abcxyz', b'1', 'CUSTOMER', NULL),
('Tien', 'Le', 'tienle@gmail.com', '0944556677', 'tienle', '$2a$10$abcxyz', b'1', 'CUSTOMER', NULL),
('Linh', 'Nguyen', 'linh@gmail.com', '0909123456', 'linhnguyen', '$2a$10$abcxyz', b'1', 'STAFF', NULL),
('Huy', 'Tran', 'huytran@gmail.com', '0912345678', 'huytran', '$2a$10$abcxyz', b'1', 'STAFF', NULL);

-- THÊM DỮ LIỆU PRODUCT
-- NailBox (category_id = 1)
INSERT INTO product (name, description, price, manufacturer, image, created_date, active, category_id) VALUES
('NailBox Basic hồng', 'Móng giả tông hồng nữ tính, dễ sử dụng', 790000, 'NailMe', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_1_e1ze7l.jpg', NOW(), b'1', 1),
('NailBox Cool Blue', 'Bộ móng tông xanh hiện đại', 810000, 'NailMe', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_2_zoerso.jpg', NOW(), b'1', 1),
('NailBox Metallic Shine', 'Móng ánh kim thời thượng', 990000, 'ShinyNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 1),
('NailBox Spring Vibe', 'Bộ móng họa tiết hoa đỏ nền xanh nhẹ nhàng', 870000, 'BloomNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/download_1_sjxuic.jpg', NOW(), b'1', 1),
('NailBox Cam gạch trầm ấm', 'Móng tông trầm ấm cho mùa thu', 930000, 'GlamNails', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_4_gllxqv.jpg', NOW(), b'1', 1),
('NailBox Party Night xanh lá', 'Móng lấp lánh cho buổi tiệc', 1050000, 'ShinyNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/images_kp1ajs.jpg', NOW(), b'1', 1),
('NailBox Matte Classy nude', 'Móng lì tinh tế cho công sở', 880000, 'NailPro', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/images_7_l3y3hs.jpg', NOW(), b'1', 1),
('NailBox Thạch trắng gạo ', 'Thiết kế ánh kim đa dạng', 990000, 'DivaNails', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 1),
('NailBox Floral Art tím', 'Bộ móng nghệ thuật hoa', 920000, 'ArtNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/download_dfg1tl.jpg', NOW(), b'1', 1),
('NailBox Gothic đen cổ điển', 'Phong cách Gothic cổ điển', 950000, 'FrenchTips', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/download_2_pkccmo.jpg', NOW(), b'1', 1),
('NailBox Basic hồng', 'Móng giả tông hồng nữ tính, dễ sử dụng', 790000, 'NailMe', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_1_e1ze7l.jpg', NOW(), b'1', 1),
('NailBox Cool Blue', 'Bộ móng tông xanh hiện đại', 810000, 'NailMe', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_2_zoerso.jpg', NOW(), b'1', 1),
('NailBox Metallic Shine', 'Móng ánh kim thời thượng', 990000, 'ShinyNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 1),
('NailBox Spring Vibe', 'Bộ móng họa tiết hoa đỏ nền xanh nhẹ nhàng', 870000, 'BloomNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/download_1_sjxuic.jpg', NOW(), b'1', 1),
('NailBox Cam gạch trầm ấm', 'Móng tông trầm ấm cho mùa thu', 930000, 'GlamNails', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/images_4_gllxqv.jpg', NOW(), b'1', 1),
('NailBox Party Night xanh lá', 'Móng lấp lánh cho buổi tiệc', 1050000, 'ShinyNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/images_kp1ajs.jpg', NOW(), b'1', 1),
('NailBox Matte Classy nude', 'Móng lì tinh tế cho công sở', 880000, 'NailPro', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/images_7_l3y3hs.jpg', NOW(), b'1', 1),
('NailBox Thạch trắng gạo ', 'Thiết kế ánh kim đa dạng', 990000, 'DivaNails', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 1),
('NailBox Floral Art tím', 'Bộ móng nghệ thuật hoa', 920000, 'ArtNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542083/download_dfg1tl.jpg', NOW(), b'1', 1),
('NailBox Gothic đen cổ điển', 'Phong cách Gothic cổ điển', 950000, 'FrenchTips', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542082/download_2_pkccmo.jpg', NOW(), b'1', 1);

INSERT INTO product (name, description, price, manufacturer, image, created_date, active, category_id) VALUES
('Starter Kit Basic', 'Bộ dụng cụ cơ bản cho người mới bắt đầu', 650000, 'NailTools', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542115/download_pgmzva.jpg', NOW(), b'1', 2),
('Pro Kit Deluxe', 'Bộ dụng cụ chuyên nghiệp, đầy đủ dụng cụ cần thiết', 1450000, 'ProNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542114/download_1_dwel0a.jpg', NOW(), b'1', 2),
('Travel Nail Kit', 'Bộ kit nhỏ gọn du lịch', 480000, 'NailOnGo', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542116/f6dbaddf02da935bb87f79f72c986ff2_medium_agohcv.jpg', NOW(), b'1', 2),
('All-in-One Nail Kit', 'Bộ trọn gói cho mọi nhu cầu làm móng', 1750000, 'AllYouNeed', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542116/shopping_q4tpms.webp', NOW(), b'1', 2),
('Starter Kit Basic', 'Bộ dụng cụ cơ bản cho người mới bắt đầu', 650000, 'NailTools', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542115/download_pgmzva.jpg', NOW(), b'1', 2),
('Pro Kit Deluxe', 'Bộ dụng cụ chuyên nghiệp, đầy đủ dụng cụ cần thiết', 1450000, 'ProNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542114/download_1_dwel0a.jpg', NOW(), b'1', 2),
('Travel Nail Kit', 'Bộ kit nhỏ gọn du lịch', 480000, 'NailOnGo', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542116/f6dbaddf02da935bb87f79f72c986ff2_medium_agohcv.jpg', NOW(), b'1', 2),
('All-in-One Nail Kit', 'Bộ trọn gói cho mọi nhu cầu làm móng', 1750000, 'AllYouNeed', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542116/shopping_q4tpms.webp', NOW(), b'1', 2);

-- Sơn Móng (category_id = 3)
INSERT INTO product (name, description, price, manufacturer, image, created_date, active, category_id) VALUES
('Sơn top nhám không màu', 'Sơn móng cứng móng, top, và dễ sử dụng', 320000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542105/download_1_ijx07o.jpg', NOW(), b'1', 3),
('Sơn gel đỏ ruby', 'Sơn móng màu đỏ ruby sang trọng, phù hợp tiệc tối', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_4_yxtowh.jpg', NOW(), b'1', 3),
('Sơn gel nude hồng', 'Sơn móng màu nude hồng tự nhiên, tôn da tay', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542113/images_lx6q7a.jpg', NOW(), b'1', 3),
('Sơn gel xanh dương', 'Màu xanh đậm, bền màu', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542107/images_5_iv6fvg.jpg', NOW(), b'1', 3),
('Sơn bóng', 'Sơn bóng phù hợp mọi loại da', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_1_meize2.jpg', NOW(), b'1', 3),
('Sơn gel nâu caramel', 'Màu đất ngọt ngào phù hợp da ngăm', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_2_txhjqx.jpg', NOW(), b'1', 3),
('Sơn gel cam cháy', 'Tông cam nổi bật cho mùa hè', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_3_a5ttae.jpg', NOW(), b'1', 3),
('Sơn gel xanh biển kim tuyến', 'Tông sáng hiện đại có nhũ bạc', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542113/images_7_qgyd9o.jpg', NOW(), b'1', 3),
('Sơn gel trắng sữa', 'Màu trắng nhẹ nhàng, tinh tế', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 3),
('Sơn gel đen bóng', 'Màu đen sang trọng, hợp phong cách cá tính', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542105/download_ermive.jpg', NOW(), b'1', 3),
('Sơn top nhám không màu', 'Sơn móng cứng móng, top, và dễ sử dụng', 320000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542105/download_1_ijx07o.jpg', NOW(), b'1', 3),
('Sơn gel đỏ ruby', 'Sơn móng màu đỏ ruby sang trọng, phù hợp tiệc tối', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_4_yxtowh.jpg', NOW(), b'1', 3),
('Sơn gel nude hồng', 'Sơn móng màu nude hồng tự nhiên, tôn da tay', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542113/images_lx6q7a.jpg', NOW(), b'1', 3),
('Sơn gel xanh dương', 'Màu xanh đậm, bền màu', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542107/images_5_iv6fvg.jpg', NOW(), b'1', 3),
('Sơn bóng', 'Sơn bóng phù hợp mọi loại da', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_1_meize2.jpg', NOW(), b'1', 3),
('Sơn gel nâu caramel', 'Màu đất ngọt ngào phù hợp da ngăm', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_2_txhjqx.jpg', NOW(), b'1', 3),
('Sơn gel cam cháy', 'Tông cam nổi bật cho mùa hè', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542106/images_3_a5ttae.jpg', NOW(), b'1', 3),
('Sơn gel xanh biển kim tuyến', 'Tông sáng hiện đại có nhũ bạc', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542113/images_7_qgyd9o.jpg', NOW(), b'1', 3),
('Sơn gel trắng sữa', 'Màu trắng nhẹ nhàng, tinh tế', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542084/vn-11134207-7ras8-m3wxg2svbx606a_oqecp3.webp', NOW(), b'1', 3),
('Sơn gel đen bóng', 'Màu đen sang trọng, hợp phong cách cá tính', 95000, 'ColorNail', 'https://res.cloudinary.com/dlujkp27n/image/upload/v1758542105/download_ermive.jpg', NOW(), b'1', 3);

-- THÊM DỮ LIỆU SALE_ORDER
INSERT INTO sale_order (created_date, address, status, user_id) VALUES
('2025-09-01 10:00:00', '123 Nguyễn Trãi', 'PENDING', 2),
('2025-09-01 11:30:00', '234 Lê Lợi', 'PENDING', 3),
('2025-09-02 09:00:00', '345 Trần Phú', 'PENDING', 4),
('2025-09-02 10:30:00', '456 Lý Thường Kiệt', 'PENDING', 5),
('2025-09-03 14:15:00', '567 Hai Bà Trưng', 'PENDING', 6),
('2025-09-04 16:45:00', '678 Nguyễn Huệ', 'COMPLETED', 7),
('2025-09-05 12:20:00', '789 Cách Mạng Tháng 8', 'REJECTED', 8);


-- THÊM DỮ LIỆU ORDER_DETAIL
INSERT INTO order_detail (order_id, product_id, unit_price, quantity) VALUES
(1, 1, 850000, 1),
(1, 3, 320000, 2),
(2, 2, 2200000, 1),
(2, 4, 95000, 1),
(2, 5, 95000, 2),
(3, 6, 95000, 2),
(4, 7, 990000, 1),
(5, 13, 95000, 3),
(6, 14, 95000, 1),
(7, 17, 95000, 2);

-- 💅 NailBox - Sản phẩm 1 (id = 1) - 5 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Móng rất đẹp và dễ dán!', 1, 1, NOW() - INTERVAL 1 DAY),
('Màu sắc tươi sáng, giống hình.', 1, 2, NOW() - INTERVAL 2 DAY),
('Giao hàng nhanh, đóng gói cẩn thận.', 1, 3, NOW() - INTERVAL 3 DAY),
('Thiết kế hợp trend, rất ưng.', 1, 4, NOW() - INTERVAL 4 DAY),
('Chất lượng tốt, bám lâu.', 1, 5, NOW() - INTERVAL 5 DAY);

-- 💅 NailBox - Sản phẩm 2 (id = 2) - 1 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Dễ sử dụng và phù hợp với người mới bắt đầu.', 2, 6, NOW() - INTERVAL 1 DAY);

-- 🧰 Kit - Sản phẩm 1 (id = 13) - 5 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Đủ đồ, xài rất tiện!', 13, 2, NOW() - INTERVAL 1 DAY),
('Bộ kit nhỏ gọn, tiện mang đi.', 13, 3, NOW() - INTERVAL 2 DAY),
('Dụng cụ chắc chắn và an toàn.', 13, 4, NOW() - INTERVAL 3 DAY),
('Rất phù hợp cho người mới học nail.', 13, 5, NOW() - INTERVAL 4 DAY),
('Giá hợp lý, chất lượng tốt.', 13, 6, NOW() - INTERVAL 5 DAY);

-- 🧰 Kit - Sản phẩm 2 (id = 14) - 1 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Bộ này phù hợp dùng hàng ngày.', 14, 7, NOW() - INTERVAL 1 DAY);

-- 🎨 Sơn móng - Sản phẩm 1 (id = 17) - 5 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Màu pastel nhẹ nhàng cực xinh!', 17, 3, NOW() - INTERVAL 1 DAY),
('Không bị lem khi sơn, rất thích.', 17, 4, NOW() - INTERVAL 2 DAY),
('Lên màu chuẩn, bền nữa.', 17, 5, NOW() - INTERVAL 3 DAY),
('Giao đúng sản phẩm, sẽ mua lại.', 17, 6, NOW() - INTERVAL 4 DAY),
('Đóng gói đẹp, màu trendy.', 17, 7, NOW() - INTERVAL 5 DAY);

-- 🎨 Sơn móng - Sản phẩm 2 (id = 18) - 1 đánh giá
INSERT INTO comment (content, product_id, user_id, created_date) VALUES
('Màu hơi nhạt nhưng phù hợp da sáng.', 18, 8, NOW() - INTERVAL 1 DAY);
