// S92_UsingAJar.groovy
// Using classes from a Java library (.jar). The jar must be on the Build Path:
//   Eclipse: right-click project > Build Path > Add External Archives... > lib/datatools.jar
//   Terminal: groovy -cp lib/datatools.jar S92_UsingAJar.groovy
import datatools.CsvLineParser
import datatools.Ean13

// 1. Static methods are called exactly as in Java
def line = 'P-100,"Tea, green (50 bags)",4.20,"Supplier ""Leaf"" Ltd"'
println "split(',') : ${line.split(',').size()} fields (wrong)"
def fields = CsvLineParser.parse(line)
println "CsvLineParser: ${fields.size()} fields ${fields}"

// 2. A Java List is returned, so GDK methods work on it
println "upper names: ${fields.collect { it.toUpperCase() }.take(2)}"

// 3. Validating data with the library
['5012345678900', '5012345678901', '50123', null].each { code ->
    println "${String.valueOf(code).padRight(14)} valid=${Ean13.isValid(code)}"
}
println "check digit for 501234567890: ${Ean13.checkDigit('501234567890')}"

// 4. Java exceptions arrive as normal exceptions
try {
    Ean13.checkDigit('12AB')
} catch (IllegalArgumentException e) {
    println "caught: ${e.message}"
}
