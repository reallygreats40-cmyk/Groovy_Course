// Activity43_CustomExceptions.groovy
// Activity 43: Define payment exceptions and use them to report problems precisely.
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: A base class PaymentException extends RuntimeException with a paymentId field,
//         and a constructor (String paymentId, String message, Throwable cause = null)
//         that calls super("<id>: <message>".toString(), cause)
// TODO

// Then three subclasses:
//   InvalidAmountException(String id, String value, Throwable cause = null)
//   InvalidDateException(String id, String value, Throwable cause)
//   UnknownCurrencyException(String id, String currency) with a 'currency' field
// TODO


def rates = [GBP: 1.00, EUR: 0.86, USD: 0.79]

// Step 2: Map toPayment(String[] f, Map rates): convert the amount (wrap a
//         NumberFormatException in InvalidAmountException; also throw it for amounts <= 0),
//         parse the date (wrap DateTimeParseException), check the currency, and return
//         [id:, date:, payer:, gbp: amount x rate rounded to 2 places]
// TODO


// Step 3: Loop over the rows; catch UnknownCurrencyException first (collect e.currency),
//         then PaymentException for everything else
def payments = [], unknownCurrencies = [] as Set, problems = 0
// TODO

    // Step 4: In the PaymentException block, print the class name, the message
    //         and the cause's class name when there is one


// Step 5: Print the summary and the total in GBP
// TODO

