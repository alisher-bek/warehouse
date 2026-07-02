-- 1. Sekvensiyani yaratish
CREATE SEQUENCE id_seq START WITH 1 INCREMENT BY 1;

-- 2. Product jadvali
CREATE TABLE product (
                         id serial PRIMARY KEY,
                         name VARCHAR(50) NOT NULL,
                         type VARCHAR(255),
                         is_active BOOLEAN
);

-- 3. Shop jadvali
CREATE TABLE shop (
                      id INTEGER PRIMARY KEY,
                      name VARCHAR(255),
                      address VARCHAR(255)
);

-- 4. Warehouse jadvali
CREATE TABLE warehouse (
                           id INTEGER PRIMARY KEY,
                           name VARCHAR(255),
                           address VARCHAR(255)
);

-- 5. ShopProductRelation jadvali
CREATE TABLE shop_product_relation (
                                       id INTEGER PRIMARY KEY,
                                       warehouse_id INTEGER,
                                       shop_id INTEGER,
                                       product_id INTEGER,
                                       weight INTEGER,
                                       count INTEGER
);

-- 6. WarehouseProductRelation jadvali
CREATE TABLE warehouse_product_relation (
                                            id INTEGER PRIMARY KEY,
                                            warehouse_id INTEGER,
                                            product_id INTEGER,
                                            weight INTEGER,
                                            count INTEGER
);