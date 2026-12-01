// Step5Check.groovy: checks DELETE (deleteProduct)
def file = File.createTempFile('stock', '.csv')
file.text = new File('data/stock_start.csv').text

assert StockStore.deleteProduct(file, 'P005') == true
assert StockStore.findProduct(file, 'P005') == null
assert StockStore.readProducts(file).size() == 4
assert file.readLines()[0] == StockStore.HEADER                  // header kept

assert StockStore.deleteProduct(file, 'P005') == false            // already gone

file.delete()
println 'STEP 5 PASSED: delete works'
