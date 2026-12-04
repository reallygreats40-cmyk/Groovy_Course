// Activity65_DataChecks.groovy
// Activity 65: Check the transactions file with assertions before it is used.

// Step 1: Read data/transactions.csv into a list of maps (header row gives the keys,
//         split(',', -1) keeps empty fields); print the row count and the columns
// TODO

// Step 2: Write two power asserts that must pass: the header is exactly
//         [id, date, account, type, amount, currency, category], and every row has 7 values
// TODO

// Step 3: Build a map of named checks: name -> closure returning true or false.
//         ids unique; amount is a number (ignore a leading £); type is credit or debit;
//         currency is GBP or EUR; date is a real date (try LocalDate.parse); category present
// TODO

// Step 4: Run every check; print PASS or FAIL with the ids of the rows that break it
// TODO

// Step 5: Write an assert with a message (assert condition : 'message') that fails because
//         of T003's type 'Debit'; catch AssertionError and print the first line of e.message;
//         finally print how many checks failed
// TODO
