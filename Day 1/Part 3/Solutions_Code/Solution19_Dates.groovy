// Solution19_Dates.groovy
// Activity 19: Parse dates in three formats and derive date fields.
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters

// Step 1: One formatter per format found in the file
def uk   = DateTimeFormatter.ofPattern('dd/MM/yyyy')
def text = DateTimeFormatter.ofPattern('d MMM yyyy', Locale.UK)

def records = new File('data/transactions.csv').readLines().drop(1)
def firstDate = LocalDate.parse('2026-11-02')        // start of the reporting week

for (record in records) {
    def f = record.split(',', -1)
    def v = f[1].trim()

    // Step 2: Recognise the format with a regex, then parse
    LocalDate date = null
    if (v ==~ /\d{4}-\d{2}-\d{2}/)               date = LocalDate.parse(v)
    else if (v ==~ /\d{2}\/\d{2}\/\d{4}/)         date = LocalDate.parse(v, uk)
    else if (v ==~ /\d{1,2} [A-Z][a-z]{2} \d{4}/) date = LocalDate.parse(v, text)

    if (date == null) { println "${f[0]}: unrecognised date '${v}'"; continue }

    // Step 3: Derive day of week and week-ending Sunday
    def weekEnding = date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))

    // Step 4: Days since the start of the reporting week
    def dayNumber = ChronoUnit.DAYS.between(firstDate, date) + 1

    // Step 5: Print the original and derived values
    println "${f[0]} ${v.padRight(11)} -> ${date} ${date.dayOfWeek.toString().take(3)} " +
            "week ending ${weekEnding.format(uk)}  day ${dayNumber}"
}
