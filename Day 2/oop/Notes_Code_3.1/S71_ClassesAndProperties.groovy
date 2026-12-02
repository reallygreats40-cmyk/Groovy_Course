// S71_ClassesAndProperties.groovy
// A class describes a kind of object: its data (properties) and behaviour (methods).

class Product {
    String sku                        // a PROPERTY: Groovy adds getSku() and setSku()
    String name
    BigDecimal unitPrice
    int quantity = 0                  // default value

    BigDecimal getStockValue() {      // a getter with no field: a DERIVED property
        quantity * unitPrice
    }
    void restock(int amount) {        // a method that changes the object's state
        quantity += amount
    }
    String toString() { "${sku} ${name} x${quantity}" }
}

// Named-argument (map) constructor: set any properties by name
def widget = new Product(sku: 'W-01', name: 'Widget', unitPrice: 2.50, quantity: 40)
def gadget = new Product(sku: 'G-07', name: 'Gadget', unitPrice: 19.99)

println widget                              // uses toString()
println "${widget.name} value ${widget.stockValue}"   // property syntax calls the getter
gadget.restock(5)
gadget.quantity += 1                        // property syntax calls setQuantity(...)
println "${gadget} value ${gadget.getStockValue()}"

// Each object holds its own data
def products = [widget, gadget]
println "total stock value: ${products.sum { it.stockValue }}"
println "class: ${widget.getClass().name}"
