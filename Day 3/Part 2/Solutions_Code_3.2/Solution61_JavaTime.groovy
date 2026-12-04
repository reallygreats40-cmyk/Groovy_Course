// Solution61_JavaTime.groovy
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

// Step 1: The formats found in the data, tried in order. STRICT resolution with 'uuuu'
// refuses impossible dates such as 31/11/2026 (the default quietly gives 30 November).
def formats = [DateTimeFormatter.ISO_LOCAL_DATE,                                         // 2026-11-02
               DateTimeFormatter.ofPattern('dd/MM/uuuu'),                                  // 03/11/2026
               DateTimeFormatter.ofPattern('d MMM uuuu', Locale.UK)]                       // 4 Nov 2026
               .collect { it.withResolverStyle(ResolverStyle.STRICT) }

// Step 2: A method that returns a LocalDate, or throws for an unknown format
LocalDate toDate(String text, List<DateTimeFormatter> formats) {
    if (text.contains('T')) return LocalDateTime.parse(text).toLocalDate()   // date and time
    for (f in formats) {
        try { return LocalDate.parse(text, f) } catch (DateTimeParseException ignored) { }
    }
    throw new IllegalArgumentException("Unknown date format: ${text}")
}

// Step 3: Convert every order date and show the details
def orders = new JsonSlurper().parse(new File('data/orders.json')).orders
orders.each { o ->
    def d = toDate(o.date, formats)
    println "${o.id} ${o.date.padRight(20)} -> ${d}  ${d.dayOfWeek.toString().take(3)}  " +
            "week ${d.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR)}  age ${ChronoUnit.DAYS.between(d, TODAY)}d"
}

// Step 4: Pending orders older than 5 days, and orders per weekday
def dated = orders.collect { it + [day: toDate(it.date, formats)] }
def overdue = dated.findAll { it.status == 'pending' && ChronoUnit.DAYS.between(it.day, TODAY) > 5 }
println "pending > 5 days: ${overdue*.id}"
println "per weekday: ${dated.countBy { it.day.dayOfWeek }.sort()}"

// Step 5: Unknown formats are reported, not ignored
['2026/11/10', '31/11/2026'].each { t ->
    try { toDate(t, formats) } catch (IllegalArgumentException e) { println "refused: ${e.message}" }
}
println "range: ${dated*.day.min()} to ${dated*.day.max()}, " +
        "span ${ChronoUnit.DAYS.between(dated*.day.min(), dated*.day.max())} days"
