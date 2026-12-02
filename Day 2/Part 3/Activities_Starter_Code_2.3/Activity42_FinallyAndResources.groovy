// Activity42_FinallyAndResources.groovy
// Activity 42: Use finally for reporting, and with... methods for safe file handling.

// Step 1: Read data/payments.csv with withReader { reader -> ... }, adding each
//         line to 'lines' (loop while reader.readLine() is not null)
def lines = []
// TODO


// Step 2: For each data row: try to convert the amount; throw an
//         IllegalArgumentException if it is negative; add valid amounts to total.
//         Catch IllegalArgumentException (it also covers NumberFormatException) and print the message.
//         In finally, add one to 'checked'.
def checked = 0, total = 0.00
// TODO


// Step 3: Write output/amount_check.txt with withWriter { w -> w.writeLine ... }
//         (create the folder first with parentFile.mkdirs())
// TODO


// Step 4: Write a method firstPayer(List<String> rows) that returns the payer of the
//         first data row from inside try, and prints a message in finally
// TODO


// Step 5: try-with-resources: try (def reader = new File('data/fx_rates.csv').newReader()) { ... }
// TODO

