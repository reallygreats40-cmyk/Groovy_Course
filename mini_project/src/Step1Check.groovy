// Step1Check.groovy: checks READ (readProducts, findProduct)
def file = new File('data/stock_start.csv')
assert file.exists()                                    // is the data file in the right folder?

def rows = StockStore.readProducts(file)
assert rows.size() == 5                                 // 5 products, header not counted
assert rows[0] == 'P001,Widget,40,2.50'

assert StockStore.findProduct(file, 'P002') == 'P002,Gadget,12,19.99'
assert StockStore.findProduct(file, 'P999') == null     // unknown id
println 'STEP 1 PASSED: read and find work'
