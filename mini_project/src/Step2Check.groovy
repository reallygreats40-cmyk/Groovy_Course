// Step2Check.groovy: checks VALIDATE (checkProduct, stockValue, totalValue)
assert StockStore.checkProduct('P006', 'Charger', '8', '24.99')    == ''
assert StockStore.checkProduct('P006', 'Charger', ' 8 ', '24.99')  == ''    // spaces are trimmed
assert StockStore.checkProduct('P006', '', '8', '24.99')           == 'missing name'
assert StockStore.checkProduct('P006', 'Charger', 'ten', '24.99')  == 'stock is not a whole number'
assert StockStore.checkProduct('P006', 'Charger', '-3', '24.99')   == 'negative stock'
assert StockStore.checkProduct('P006', 'Charger', '8', 'free')     == 'price is not a number'
assert StockStore.checkProduct('P006', 'Charger', '8', '0')        == 'price must be above zero'

assert StockStore.stockValue('12', '19.99') == 239.88
assert StockStore.stockValue('3', '0.333')  == 1.00                // 0.999 rounds to 1.00
assert StockStore.totalValue(new File('data/stock_start.csv')) == 867.03
println 'STEP 2 PASSED: validation and stock value work'
