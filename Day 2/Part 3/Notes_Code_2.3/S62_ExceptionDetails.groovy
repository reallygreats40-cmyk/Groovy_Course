// S62_ExceptionDetails.groovy
// What an exception tells you, and how to add context when re-throwing.

def parseQuantity(String text, String orderId) {
    try {
        return text.toInteger()
    } catch (NumberFormatException e) {
        // Wrap the low-level error in one that says WHERE it happened,
        // and keep the original as the 'cause'
        throw new IllegalArgumentException("Order ${orderId}: bad quantity '${text}'", e)
    }
}

try {
    parseQuantity('ten', '1004')
} catch (IllegalArgumentException e) {
    println "type    : ${e.class.simpleName}"
    println "message : ${e.message}"
    println "cause   : ${e.cause.class.simpleName}: ${e.cause.message}"
    println "where   : ${e.stackTrace.find { it.fileName?.startsWith('S62') }}"
}

// Report errors on stderr so they are kept apart from normal output
try {
    new File('data/missing.csv').text
} catch (FileNotFoundException e) {
    System.err.println "ERROR: ${e.message}"
}
