// Activity06_ValueClassifier.groovy
// Activity 6: Classify raw values so that bad data can be found early.

def records = new File('data/orders.csv').readLines().drop(1)

// Step 1: Counters for the quantity column
// TODO: def integers = 0, decimals = 0, blanks = 0, texts = 0


// Step 2: Classify each quantity value (column index 4)
// TODO: for each record: def qty = record.split(',', -1)[4].trim()
// TODO: isInteger() -> integers++, isBigDecimal() -> decimals++,
//       isEmpty() -> blanks++, otherwise texts++ and print the value to System.err
// TODO: print a one-line summary of the four counters


// Step 3: Check the order_date column (index 1): yyyy-MM-dd,
//         month 1-12 and day 1-31
def validDates = 0
// TODO: split the date on '-' into parts
// TODO: ok = parts.length == 3 && all parts are integers &&
//            month in 1..12 && day in 1..31
// TODO: if ok -> validDates++ else print the invalid date to System.err


// Step 4: Print the date summary
// TODO: valid count and invalid count (records.size() - validDates)

