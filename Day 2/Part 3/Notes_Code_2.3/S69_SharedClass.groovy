// S69_SharedClass.groovy
// Uses the DataUtils class from DataUtils.groovy (same Eclipse project).
// Terminal: compile it first, e.g. groovyc -d classes DataUtils.groovy,
// then run: groovy -cp classes S69_SharedClass.groovy

def records = DataUtils.readCsv('data/sales.csv')
println "${records.size()} records, columns ${records[0].keySet()}"

def revenue = records.findAll { it.quantity }
                     .sum { it.quantity.toInteger() * DataUtils.toMoney(it.unit_price) }
println "revenue ${revenue}"
