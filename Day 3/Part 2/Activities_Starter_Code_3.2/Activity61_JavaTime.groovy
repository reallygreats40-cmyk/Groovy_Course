// Activity61_JavaTime.groovy
// Activity 61: Normalise order dates written in four different formats, using java.time.
import groovy.json.JsonSlurper
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.time.temporal.ChronoUnit
import java.time.temporal.IsoFields

def TODAY = LocalDate.of(2026, 11, 10)

// Step 1: A list of formatters to try in order: ISO_LOCAL_DATE, 'dd/MM/uuuu' and
//         'd MMM uuuu' (Locale.UK), the last two with withResolverStyle(ResolverStyle.STRICT)
// TODO

// Step 2: Write LocalDate toDate(String text, List<DateTimeFormatter> formats):
//         text containing 'T' -> LocalDateTime.parse(text).toLocalDate();
//         otherwise try each format, catching DateTimeParseException;
//         if none works, throw IllegalArgumentException("Unknown date format: ...")
// TODO

// Step 3: For each order print id, original text, the LocalDate, a 3-letter day,
//         the ISO week (d.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR)) and the age in days
// TODO

// Step 4: Print pending orders older than 5 days, and the count of orders per weekday
// TODO

// Step 5: Show that '2026/11/10' and '31/11/2026' are refused; print the earliest and
//         latest dates and the number of days between them
// TODO
