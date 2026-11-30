// Solution10_CleanNames.groovy
// Activity 10: Standardise customer names and regions.

def records = new File('data/customers.csv').readLines().drop(1)

for (record in records) {
    def f = record.split(',', -1)

    // Step 1: Remove outer spaces and collapse inner runs of spaces
    def name = f[1].trim().tokenize(' ').join(' ')

    // Step 2: Convert the name to Title Case word by word
    def titleName = name.toLowerCase().split(' ')*.capitalize().join(' ')

    // Step 3: Standardise the region: trimmed, first letter capital, rest lower case
    def region = f[5].trim().toLowerCase().capitalize()

    // Step 4: Mark blank values so that they are visible in the output
    if (titleName.isEmpty()) titleName = '<missing name>'
    if (region.isEmpty())    region = '<missing region>'

    // Step 5: Print the original and cleaned values side by side
    println "${f[0]} | [${f[1]}]".padRight(26) + "-> ${titleName.padRight(16)} | ${region}"
}
