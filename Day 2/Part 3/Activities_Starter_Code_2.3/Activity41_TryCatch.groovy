// Activity41_TryCatch.groovy
// Activity 41: Convert amounts and dates, catching the exceptions bad values cause.
import java.time.LocalDate
import java.time.format.DateTimeParseException

def rows = new File('data/payments.csv').readLines().drop(1)*.split(',', -1)
def badAmounts = 0, badDates = 0

for (f in rows) {
    // Step 1: Convert the amount with new BigDecimal(f[3]) inside try;
    //         catch NumberFormatException, count it and print a message
    BigDecimal amount = null
    // TODO


    // Step 2: Parse the date with LocalDate.parse(f[1]) inside try;
    //         catch DateTimeParseException, count it and print e.message
    LocalDate date = null
    // TODO


    // Step 3: When both succeeded, print id, date, 3-letter day, amount and currency
    // TODO

}

// Step 4: Print the number of bad amounts, bad dates and rows
// TODO


// Step 5: Multi-catch: divide 300.00 by '0', 'x' and '4'; catch
//         ArithmeticException | NumberFormatException in ONE catch block
// TODO

