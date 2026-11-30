// Activity10_CleanNames.groovy
// Activity 10: Standardise customer names and regions.

def records = new File('data/customers.csv').readLines().drop(1)

for (record in records) {
    def f = record.split(',', -1)

    // Step 1: Remove outer spaces and collapse inner runs of spaces
    // TODO: def name = f[1].trim().tokenize(' ').join(' ')


    // Step 2: Convert the name to Title Case word by word
    // TODO: lower case, split(' '), *.capitalize(), join(' ')


    // Step 3: Standardise the region (f[5]): trimmed, first letter capital, rest lower case
    // TODO


    // Step 4: Mark blank values so that they are visible in the output
    // TODO: if titleName.isEmpty() -> '<missing name>'; same for region


    // Step 5: Print the original and cleaned values side by side
    // TODO: e.g. "${f[0]} | [${f[1]}]".padRight(26) + "-> ..."

}
