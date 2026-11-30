// Solution02_JavaDates.groovy
// Activity 2: Use Java's java.time library from Groovy to work with order dates.
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

// Step 1: Parse the order and dispatch dates of order A101
def orderDate    = LocalDate.parse('2026-11-02')
def dispatchDate = LocalDate.parse('2026-11-04')

// Step 2: Print the day of the week for each date
println "Ordered on    : ${orderDate} (${orderDate.dayOfWeek})"
println "Dispatched on : ${dispatchDate} (${dispatchDate.dayOfWeek})"

// Step 3: Calculate the number of days between the two dates
def daysToDispatch = ChronoUnit.DAYS.between(orderDate, dispatchDate)
println "Days taken    : ${daysToDispatch}"

// Step 4: Use an expression to decide whether the 2-day target was met
def onTarget = daysToDispatch <= 2
println "On target?    : ${onTarget}"

// Step 5: Calculate a payment due date 30 days after dispatch and
//         format it in UK style (dd/MM/yyyy)
def ukFormat = DateTimeFormatter.ofPattern('dd/MM/yyyy')
def dueDate  = dispatchDate.plusDays(30)
println "Payment due   : ${dueDate.format(ukFormat)}"
