def sql = Db.connect()

// Add 10 to the stock of Gadget
def changed = sql.executeUpdate(
    'UPDATE products SET stock = stock + ? WHERE name = ?', [10, 'Gadget'])
println "$changed row(s) updated"

// Raise every Acme price by 10%
changed = sql.executeUpdate('''
    UPDATE products SET price = ROUND(price * 1.10, 2)
    WHERE supplier_id = (SELECT id FROM suppliers WHERE name = ?)''', ['Acme Ltd'])
println "$changed Acme price(s) raised"

def g = sql.firstRow('SELECT stock, price FROM products WHERE name = ?', ['Gadget'])
println "Gadget now: stock ${g.stock}, price ${g.price}"
assert g.stock == 22
assert g.price == 21.99
println 'STEP 5 PASSED: updates work'

sql.close()
