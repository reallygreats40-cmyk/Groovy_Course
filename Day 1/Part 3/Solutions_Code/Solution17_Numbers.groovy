// Solution17_Numbers.groovy
// Activity 17: Turn messy amount text into exact numbers and summarise them.
import java.math.RoundingMode

def records = new File('data/transactions.csv').readLines().drop(1)

BigDecimal total = 0
BigDecimal smallest = null, largest = null
def valid = 0, invalid = 0
for (record in records) {
    def f = record.split(',', -1)
    // Step 1: Remove everything except digits, the decimal point and minus
    def cleaned = f[4].replaceAll(/[^\d.\-]/, '')

    // Step 2: Convert valid values to BigDecimal; report invalid ones
    if (!cleaned.isBigDecimal()) {
        System.err.println "${f[0]}: amount '${f[4]}' is not a number"
        invalid++
        continue
    }
    def amount = cleaned.toBigDecimal().setScale(2, RoundingMode.HALF_UP)

    // Step 3: Update the total, the count, the smallest and the largest
    total += amount
    valid++
    if (smallest == null || amount < smallest) smallest = amount
    if (largest == null || amount > largest)   largest = amount
    println "${f[0]}: '${f[4]}'".padRight(24) + "-> ${amount}"
}

// Step 4: The average: divide, then round once to 2 decimal places
def average = total / valid
println "valid ${valid}, invalid ${invalid}"
println "total ${total}  smallest ${smallest}  largest ${largest}"
println "average ${average} -> ${average.setScale(2, RoundingMode.HALF_UP)}"

// Step 5: Present the total with a thousands separator
println "Total for report: ${String.format('%,.2f', total)}"
