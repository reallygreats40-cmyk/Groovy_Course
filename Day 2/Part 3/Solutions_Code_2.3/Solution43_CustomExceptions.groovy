// Solution43_CustomExceptions.groovy
// Activity 43: Define payment exceptions and use them to report problems precisely.
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: A base exception that carries the payment id ...
class PaymentException extends RuntimeException {
    String paymentId
    PaymentException(String paymentId, String message, Throwable cause = null) {
        super("${paymentId}: ${message}".toString(), cause)
        this.paymentId = paymentId
    }
}
// ... and three specific exceptions that extend it
class InvalidAmountException extends PaymentException {
    InvalidAmountException(String id, String value, Throwable cause = null) {
        super(id, "invalid amount '${value}'", cause)
    }
}
class InvalidDateException extends PaymentException {
    InvalidDateException(String id, String value, Throwable cause) { super(id, "invalid date '${value}'", cause) }
}
class UnknownCurrencyException extends PaymentException {
    String currency
    UnknownCurrencyException(String id, String currency) {
        super(id, "no exchange rate for ${currency}")
        this.currency = currency
    }
}

def rates = [GBP: 1.00, EUR: 0.86, USD: 0.79]

// Step 2: A method that converts one row, throwing the specific exceptions
Map toPayment(String[] f, Map rates) {
    BigDecimal amount
    try { amount = new BigDecimal(f[3]) }
    catch (NumberFormatException e) { throw new InvalidAmountException(f[0], f[3], e) }
    if (amount <= 0) throw new InvalidAmountException(f[0], f[3])

    LocalDate date
    try { date = LocalDate.parse(f[1]) }
    catch (DateTimeParseException e) { throw new InvalidDateException(f[0], f[1], e) }

    if (!rates.containsKey(f[4])) throw new UnknownCurrencyException(f[0], f[4])
    [id: f[0], date: date, payer: f[2], gbp: (amount * rates[f[4]]).setScale(2, java.math.RoundingMode.HALF_UP)]
}

// Step 3: Catch the specific types first, then the base type
def payments = [], unknownCurrencies = [] as Set, problems = 0
for (f in new File('data/payments.csv').readLines().drop(1)*.split(',', -1)) {
    try {
        payments << toPayment(f, rates)
    } catch (UnknownCurrencyException e) {
        unknownCurrencies << e.currency
        println "CURRENCY ${e.message}"
        problems++
    } catch (PaymentException e) {
        // Step 4: Show the type, the message and, where present, the original cause
        def cause = e.cause ? " (cause: ${e.cause.class.simpleName})" : ''
        println "${e.class.simpleName.padRight(22)} ${e.message}${cause}"
        problems++
    }
}

// Step 5: Summary
println "converted ${payments.size()}, problems ${problems}, unknown currencies ${unknownCurrencies}"
println "total in GBP: ${payments.sum { it.gbp }}"
