// Step3Check.groovy: checks CREATE (addProduct)
// The test works on a temporary copy, so your real data never changes.
def file = File.createTempFile('stock', '.csv')
file.text = new File('data/stock_start.csv').text

assert StockStore.addProduct(file, 'P006', 'Charger', '8', '24.99') == ''
assert StockStore.readProducts(file).size() == 6
assert StockStore.findProduct(file, 'P006') == 'P006,Charger,8,24.99'

assert StockStore.addProduct(file, 'P001', 'Widget', '5', '2.50')  == 'P001 already exists'
assert StockStore.addProduct(file, 'P007', 'Hinge', '-3', '1.75')  == 'negative stock'
assert StockStore.readProducts(file).size() == 6                  // nothing extra was added

file.delete()
println 'STEP 3 PASSED: create works and bad products are rejected'
