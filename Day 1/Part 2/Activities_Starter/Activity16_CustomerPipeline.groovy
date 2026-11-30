// Activity16_CustomerPipeline.groovy
// Activity 16: A customer-standardisation pipeline using strings,
// operators, ?. and ?: (no regular expressions).
// Arguments (optional): [inputFile] [outputFolder]

// Step 1: Configuration with Elvis defaults; stop if the input is missing
// TODO: inputFile from args[0] or 'data/customers.csv'; outDir from args[1] ?: 'output'
// TODO: exit with code 1 if inputFile does not exist; outDir.mkdirs()
// TODO: csvOut = clean_customers.csv and reportOut = customer_report.txt in outDir


// TODO: read the records (skip header); create two StringBuilders:
//       csv (with the header line) and report (with a centred title)
def problems = 0
def letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
def digits  = '0123456789'

// TODO: for each record, split with split(',', -1) and then:
    // Step 2: Clean every field null-safely, with defaults
    //   name: lower case, tokenize(' '), *.capitalize(), join(' '), ?: 'Unknown'
    //   email: trim, lower case, ?: ''
    //   phone: remove ' ', '-', '(' and ')' with replace(), ?: ''
    //   postcode: upper case, remove spaces, ?: ''; if 5+ characters,
    //             pc[0..-4] + ' ' + pc[-3..-1]
    //   region: trim, lower case, capitalize, ?: 'Unknown'
    //   limit: BigDecimal if numeric, otherwise 0.00

    // Step 3: Validate with string methods (as in Activity 13) and collect
    //   the issues in one string: def issues = ''  then  issues += ' email'
    //   etc. for name, email, phone (11 digits starting 0), postcode and
    //   region (in the list of four regions)
    //   status = issues ? "CHECK:${issues}" : 'OK'; count problems

    // Step 4: Append the cleaned CSV row to csv, and a formatted line to report:
    //   String.format('%-5s %-18s %-8s %9.2f  %s%n', id, name, region, limit, status)


// Step 5: Write both files, print the report and a summary on stdout,
//         and a warning with the number of problems on System.err
// TODO

