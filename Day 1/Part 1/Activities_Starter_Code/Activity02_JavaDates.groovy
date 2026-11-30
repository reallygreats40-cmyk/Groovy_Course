// Activity02_JavaDates.groovy
// Activity 2: Use Java's java.time library from Groovy to work with order dates.
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

// Step 1: Parse the order and dispatch dates of order A101
// TODO: def orderDate = LocalDate.parse('2026-11-02')
// TODO: def dispatchDate = LocalDate.parse('2026-11-04')


// Step 2: Print the day of the week for each date
// TODO: a LocalDate has a dayOfWeek property (Java getter getDayOfWeek())


// Step 3: Calculate the number of days between the two dates
// TODO: ChronoUnit.DAYS.between(start, end)


// Step 4: Use an expression to decide whether the 2-day target was met
// TODO: def onTarget = <comparison expression>; then print it


// Step 5: Calculate a payment due date 30 days after dispatch and
//         format it in UK style (dd/MM/yyyy)
// TODO: DateTimeFormatter.ofPattern('dd/MM/yyyy') and dispatchDate.plusDays(30)
// TODO: print dueDate.format(formatter)

