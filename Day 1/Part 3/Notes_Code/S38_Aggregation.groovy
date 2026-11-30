// S38_Aggregation.groovy
// Group and total data with maps: the heart of many pipeline steps.

def lines = new File('data/sales.csv').readLines().drop(1)

def revenueByRegion = [:]          // region -> total revenue
def ordersByRegion  = [:]          // region -> number of orders
def productsByRegion = [:]         // region -> Set of products (nested collection)

for (line in lines) {
    def f = line.split(',', -1)
    def region = f[2], product = f[3]
    if (!f[4].isInteger()) continue                 // skip rows without a quantity
    def revenue = f[4].toInteger() * f[5].toBigDecimal()

    revenueByRegion[region] = (revenueByRegion[region] ?: 0) + revenue
    ordersByRegion[region]  = (ordersByRegion[region] ?: 0) + 1
    if (!productsByRegion[region]) productsByRegion[region] = [] as Set
    productsByRegion[region] << product
}

for (e in revenueByRegion.sort()) {               // sort() on a map: by key
    println "${e.key.padRight(6)} orders ${ordersByRegion[e.key]}  " +
            "revenue ${e.value.toString().padLeft(6)}  products ${productsByRegion[e.key]}"
}
println "Grand total: ${revenueByRegion.values().sum()}"
