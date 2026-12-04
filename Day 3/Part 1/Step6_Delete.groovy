import java.sql.SQLException

def sql = Db.connect()

// 1. Delete one product
def gone = sql.executeUpdate('DELETE FROM products WHERE name = ?', ['Cable'])
println "$gone product deleted"

// 2. Try to delete a supplier that still has products
try {
    sql.executeUpdate('DELETE FROM suppliers WHERE name = ?', ['Bolt & Co'])
} catch (SQLException e) {
    println 'Blocked by the foreign key: Bolt & Co still has products'
}

// 3. Delete the children first, then the parent
sql.executeUpdate('''
    DELETE FROM products
    WHERE supplier_id = (SELECT id FROM suppliers WHERE name = ?)''', ['Bolt & Co'])
sql.executeUpdate('DELETE FROM suppliers WHERE name = ?', ['Bolt & Co'])

def left = sql.rows('SELECT name FROM products ORDER BY name')*.name
println "Products left: $left"
assert left == ['Gadget', 'Widget']
assert sql.firstRow('SELECT COUNT(*) AS n FROM suppliers').n == 1
println 'STEP 6 PASSED: deletes work'

sql.close()
