// Activity17_Numbers.groovy
// Activity 17: Turn messy amount text into exact numbers and summarise them.
import java.math.RoundingMode

def records = new File('data/transactions.csv').readLines().drop(1)

BigDecimal total = 0
BigDecimal smallest = null, largest = null
def valid = 0, invalid = 0
for (record in records) {
    def f = record.split(',', -1)
    // Step 1: Remove everything except digits, the decimal point and minus
    // TODO: def cleaned = f[4].replaceAll(/[^\d.\-]/, '')


    // Step 2: Convert valid values to BigDecimal (2 decimal places, HALF_UP);
    //         report invalid ones on System.err, count them, and continue
    // TODO


    // Step 3: Update the total, the count, the smallest and the largest
    // TODO: if (smallest == null || amount < smallest) smallest = amount  (same idea for largest)
    // TODO: print the original text and the converted amount

}

// Step 4: The average: divide, then round once to 2 decimal places
// TODO: def average = total / valid  then print it raw and with setScale(2, RoundingMode.HALF_UP)


// Step 5: Present the total with a thousands separator
// TODO: String.format('%,.2f', total)

