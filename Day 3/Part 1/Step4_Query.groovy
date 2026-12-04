def sql = Db.connect()

println '--- All products ---'
sql.eachRow('SELECT id, name, price, stock FROM products ORDER BY id') { r ->
    println "${r.id}  ${r.name.padRight(9)}  price ${r.price}  stock ${r.stock}"
}

println '--- Products with their supplier (JOIN) ---'
def joined = sql.rows('''
    SELECT p.name AS product, s.name AS supplier, s.city
    FROM products p
    JOIN suppliers s ON p.supplier_id = s.id
    ORDER BY s.name, p.name''')
joined.each { println "${it.product.padRight(9)} from ${it.supplier} (${it.city})" }

println '--- Low stock (fewer than 30) ---'
def low = sql.rows('SELECT name FROM products WHERE stock < ?', [30])
println low*.name
assert low*.name.sort() == ['Gadget', 'Sprocket']
println 'STEP 4 PASSED: queries work'

sql.close()
