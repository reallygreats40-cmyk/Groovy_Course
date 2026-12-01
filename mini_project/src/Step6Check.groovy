// Step6Check.groovy: run StockApp.groovy first, then this check.
def file = new File('data/stock.csv')
assert file.exists()                                             // did the app create it?

assert StockStore.readProducts(file).size() == 5
assert StockStore.findProduct(file, 'P006') == 'P006,Charger,8,24.99'   // created
assert StockStore.findProduct(file, 'P002') == 'P002,Gadget,10,19.99'   // updated
assert StockStore.findProduct(file, 'P005') == null                     // deleted
assert StockStore.findProduct(file, 'P007') == null                     // rejected
assert StockStore.totalValue(file) == 980.47
println 'STEP 6 PASSED: the stock control app works'
