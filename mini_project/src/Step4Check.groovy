// Step4Check.groovy: checks UPDATE (updateStock)
def file = File.createTempFile('stock', '.csv')
file.text = new File('data/stock_start.csv').text

assert StockStore.updateStock(file, 'P002', '10') == ''
assert StockStore.findProduct(file, 'P002') == 'P002,Gadget,10,19.99'
assert StockStore.findProduct(file, 'P001') == 'P001,Widget,40,2.50'   // other rows unchanged
assert StockStore.readProducts(file).size() == 5

assert StockStore.updateStock(file, 'P009', '10') == 'P009 not found'
assert StockStore.updateStock(file, 'P002', 'x')  == 'stock is not a whole number'

file.delete()
println 'STEP 4 PASSED: update works'
