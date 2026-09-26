INSERT INTO app_user (name, email, password) VALUES
('Riya Verma', 'riya.verma@gmail.com','pwdRiya123'),
('Karan Mehta', 'karan.mehta@gmail.com','karan@456'),
('Sneha Patel', 'sneha.patel@gmail.com','sneha#789'),
('Amit Singh', 'amit.singh@gmail.com','amitPwd001'),
('Pooja Nair', 'pooja.nair@gmail.com','poojaN@12'),
('Rahul Khanna', 'rahul.khanna@gmail.com','rahulPwd34'),
('Neha Gupta', 'neha.gupta@gmail.com','nehaG!56'),
('Vikas Malhotra', 'vikas.malhotra@gmail.com','vikasM78'),
('Ananya Iyer', 'ananya.iyer@gmail.com','ananya@90'),
('Rohit Bansal', 'rohit.bansal@gmail.com','rohitB@11'),
('Simran Kaur', 'simran.kaur@gmail.com','simranPwd22'),
('Arjun Reddy', 'arjun.reddy@gmail.com','arjunR#33'),
('Kavya Joshi', 'kavya.joshi@gmail.com','kavyaJ44'),
('Siddharth Jain', 'siddharth.jain@gmail.com','sidJain55'),
('Nikita Shah', 'nikita.shah@gmail.com','nikitaS66'),
('Aditya Kulkarni', 'aditya.k@gmail.com','adiK77'),
('Priyanshi Agarwal', 'priyanshi.agarwal@gmail.com','priyaA88'),
('Mohit Chawla', 'mohit.chawla@gmail.com','mohitC99'),
('Ishita Roy', 'ishita.roy@gmail.com','ishitaR100'),
('Manish Pandey', 'manish.pandey@gmail.com','manishP101');




INSERT INTO user_roles (user_id, roles) VALUES
-- user 1: only RIDER
(1, 'RIDER'),

-- users 2–20: RIDER + DRIVER
(2, 'RIDER'), (2, 'DRIVER'),
(3, 'RIDER'), (3, 'DRIVER'),
(4, 'RIDER'), (4, 'DRIVER'),
(5, 'RIDER'), (5, 'DRIVER'),
(6, 'RIDER'), (6, 'DRIVER'),
(7, 'RIDER'), (7, 'DRIVER'),
(8, 'RIDER'), (8, 'DRIVER'),
(9, 'RIDER'), (9, 'DRIVER'),
(10, 'RIDER'), (10, 'DRIVER'),
(11, 'RIDER'), (11, 'DRIVER'),
(12, 'RIDER'), (12, 'DRIVER'),
(13, 'RIDER'), (13, 'DRIVER'),
(14, 'RIDER'), (14, 'DRIVER'),
(15, 'RIDER'), (15, 'DRIVER'),
(16, 'RIDER'), (16, 'DRIVER'),
(17, 'RIDER'), (17, 'DRIVER'),
(18, 'RIDER'), (18, 'DRIVER'),
(19, 'RIDER'), (19, 'DRIVER'),
(20, 'RIDER'), (20, 'DRIVER');



INSERT INTO rider(user_id,rating)VALUES
(1,4.9);


INSERT INTO driver ( user_id, rating, available, current_location) VALUES
( 2, 4.7, true, ST_GeomFromText('POINT(77.1025 28.7041)', 4326)),
( 3, 4.5, true, ST_GeomFromText('POINT(77.2090 28.6139)', 4326)),
( 4, 4.6, true, ST_GeomFromText('POINT(77.2167 28.6667)', 4326)),
( 5, 4.8, true, ST_GeomFromText('POINT(77.0689 28.4595)', 4326)),
( 6, 4.4, true, ST_GeomFromText('POINT(77.0820 28.5355)', 4326)),
( 7, 4.3, true, ST_GeomFromText('POINT(77.1873 28.5437)', 4326)),
(8, 4.9, true, ST_GeomFromText('POINT(77.1250 28.7045)', 4326)),
( 9, 4.2, true, ST_GeomFromText('POINT(77.2400 28.6500)', 4326)),
( 10, 4.6, true, ST_GeomFromText('POINT(77.0900 28.6200)', 4326)),
( 11, 4.5, true, ST_GeomFromText('POINT(77.1800 28.5800)', 4326)),
( 12, 4.7, true, ST_GeomFromText('POINT(77.2600 28.6300)', 4326)),
( 13, 4.4, true, ST_GeomFromText('POINT(77.0500 28.6700)', 4326)),
(14, 4.6, true, ST_GeomFromText('POINT(77.1400 28.7100)', 4326)),
( 15, 4.8, true, ST_GeomFromText('POINT(77.2000 28.6900)', 4326)),
( 16, 4.3, true, ST_GeomFromText('POINT(77.2300 28.6100)', 4326)),
( 17, 4.9, true, ST_GeomFromText('POINT(77.1100 28.6400)', 4326)),
( 18, 4.5, true, ST_GeomFromText('POINT(77.1700 28.6600)', 4326)),
( 19, 4.6, true, ST_GeomFromText('POINT(77.0900 28.7000)', 4326)),
( 20, 4.7, true, ST_GeomFromText('POINT(77.1500 28.6000)', 4326));


INSERT INTO wallet(user_id,balance)VALUES
(1,100.0),
(2,500);