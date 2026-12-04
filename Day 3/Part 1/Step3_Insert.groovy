def sql = Db.connect()

// Parent rows first: executeInsert returns the new id
def acmeId = sql.executeInsert(
    'INSERT INTO suppliers (name, city) VALUES (?, ?)', ['Acme Ltd', 'Leeds'])[0][0]
def boltId = sql.executeInsert(
    'INSERT INTO suppliers (name, city) VALUES (?, ?)', ['Bolt & Co', 'Derby'])[0][0]
println "Suppliers added with ids $acmeId and $boltId"

// Child rows: each product points to a supplier id
def products = [
    ['Widget',   2.50, 40, acmeId],
    ['Gadget',  19.99, 12, acmeId],
    ['Sprocket', 7.25, 25, boltId],
    ['Cable',    4.99, 60, boltId]
]
products.each { p ->
    sql.executeInsert(
        'INSERT INTO products (name, price, stock, supplier_id) VALUES (?, ?, ?, ?)', p)
}

def count = sql.firstRow('SELECT COUNT(*) AS n FROM products').n
println "Products in table: $count"
assert count == 4
println 'STEP 3 PASSED: data inserted'

sql.close()
