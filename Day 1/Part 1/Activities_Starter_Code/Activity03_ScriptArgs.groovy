// Activity03_ScriptArgs.groovy
// Activity 3: Make a script configurable with arguments and defaults.
// Eclipse: Run > Run Configurations > Arguments > Program arguments
// Try: (no arguments), then  data/orders.csv 3 , then  data/orders.csv x

// Step 1: Show how many arguments were received
// TODO: print args.length and args


// Step 2: Read the input path from args[0], defaulting to data/orders.csv
// TODO: def inputPath = args.length > 0 ? ... : ...


// Step 3: Read the row limit from args[1], defaulting to '5' (keep it as text)
// TODO: def limitText = ...


// Step 4: Reject a limit that is not a whole number; print usage to
//         stderr and stop with exit code 2
// TODO: if (!limitText.isInteger()) { System.err.println ...; System.exit(2) }
// TODO: def limit = limitText.toInteger()


// Step 5: Print the first 'limit' data rows (skip the header)
// TODO: def rows = new File(inputPath).readLines().drop(1)
// TODO: for (row in rows.take(limit)) { println ... }

