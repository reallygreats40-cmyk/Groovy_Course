// Activity19_Dates.groovy
// Activity 19: Parse dates in three formats and derive date fields.
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters

// Step 1: One formatter per non-ISO format found in the file
// TODO: def uk   = DateTimeFormatter.ofPattern('dd/MM/yyyy')
// TODO: def text = DateTimeFormatter.ofPattern('d MMM yyyy', Locale.UK)

def records = new File('data/transactions.csv').readLines().drop(1)
def firstDate = LocalDate.parse('2026-11-02')        // start of the reporting week

for (record in records) {
    def f = record.split(',', -1)
    def v = f[1].trim()

    // Step 2: Recognise the format with a regex (==~), then parse
    LocalDate date = null
    // TODO: /\d{4}-\d{2}-\d{2}/ -> LocalDate.parse(v)
    // TODO: /\d{2}\/\d{2}\/\d{4}/ -> LocalDate.parse(v, uk)
    // TODO: /\d{1,2} [A-Z][a-z]{2} \d{4}/ -> LocalDate.parse(v, text)
    // TODO: if date is still null, print a message and continue


    // Step 3: Derive the week-ending Sunday
    // TODO: date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))


    // Step 4: Day number in the reporting week (first day = 1)
    // TODO: ChronoUnit.DAYS.between(firstDate, date) + 1


    // Step 5: Print the original text, the ISO date, a 3-letter day,
    //         the week ending in dd/MM/yyyy and the day number
    // TODO

}
