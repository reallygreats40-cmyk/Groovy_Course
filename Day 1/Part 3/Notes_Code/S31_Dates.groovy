// S31_Dates.groovy
// Dates and times with java.time: create, calculate, compare, format.
import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters

def d = LocalDate.parse('2026-11-04')                    // ISO yyyy-MM-dd
println "${d}  ${d.dayOfWeek}  day ${d.dayOfYear} of the year"
println "plus 30 days : ${d.plusDays(30)}"
println "minus 1 month: ${d.minusMonths(1)}"
println "month start  : ${d.withDayOfMonth(1)}"
println "month end    : ${d.with(TemporalAdjusters.lastDayOfMonth())}"
println "week ending  : ${d.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))}"

// Differences and comparisons
def due = LocalDate.of(2026, 12, 4)
println "days until due: ${ChronoUnit.DAYS.between(d, due)}"
println "period        : ${Period.between(d, due)}"           // P1M (1 month)
println "before due?   : ${d < due}  isBefore: ${d.isBefore(due)}"

// Date-times and durations
def start = LocalDateTime.parse('2026-11-04T09:15:00')
def end   = LocalDateTime.parse('2026-11-04T17:40:30')
println "duration: ${Duration.between(start, end)}"         // PT8H25M30S

// Formatting for output
println d.format(DateTimeFormatter.ofPattern('dd/MM/yyyy'))
println d.format(DateTimeFormatter.ofPattern('EEE d MMM yyyy', Locale.UK))
