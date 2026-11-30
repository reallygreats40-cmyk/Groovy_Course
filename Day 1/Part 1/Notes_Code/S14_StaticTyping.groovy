// S14_StaticTyping.groovy
// @TypeChecked asks the compiler to check types, names and method calls
// BEFORE the script runs. @CompileStatic does the same and also
// generates faster bytecode. Both can be applied to a method or a class.
import groovy.transform.TypeChecked
import groovy.transform.CompileStatic

@TypeChecked
BigDecimal lineTotal(String quantityText, String priceText) {
    int quantity = quantityText.toInteger()
    BigDecimal price = priceText.toBigDecimal()
    return quantity * price
    // return quantity * prise   // compile error: undeclared variable 'prise'
}

@CompileStatic
int countBlank(List<String> fields) {
    int blanks = 0
    for (String f : fields) { if (f.trim().isEmpty()) blanks++ }
    return blanks
}

println "Line total  : ${lineTotal('4', '2.50')}"
println "Blank fields: ${countBlank(['1006', 'West', '', ' '])}"
