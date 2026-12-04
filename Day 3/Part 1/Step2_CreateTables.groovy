def sql = Db.connect()

// Drop the child table first, then the parent
sql.execute 'DROP TABLE IF EXISTS products'
sql.execute 'DROP TABLE IF EXISTS suppliers'

sql.execute '''
    CREATE TABLE suppliers (
        id    INT AUTO_INCREMENT PRIMARY KEY,
        name  VARCHAR(50) NOT NULL,
        city  VARCHAR(50)
    )'''

sql.execute '''
    CREATE TABLE products (
        id          INT AUTO_INCREMENT PRIMARY KEY,
        name        VARCHAR(50)  NOT NULL,
        price       DECIMAL(8,2) NOT NULL,
        stock       INT          NOT NULL,
        supplier_id INT          NOT NULL,
        FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
    )'''

def tables = sql.rows('SHOW TABLES').collect { it[0] }
println "Tables: $tables"
assert tables.containsAll(['suppliers', 'products'])
println 'STEP 2 PASSED: both tables created'

sql.close()
