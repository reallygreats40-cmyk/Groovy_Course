// S02_JavaInterop.groovy
// Any Java class can be used directly from Groovy.
// Here java.time handles the dates found in a sales record.
import java.time.LocalDate
import java.time.temporal.ChronoUnit

def orderDate    = LocalDate.parse('2026-11-02')   // static Java method
def dispatchDate = LocalDate.parse('2026-11-05')

println "Order day       : ${orderDate.dayOfWeek}"  // getDayOfWeek()
println "Days to dispatch: ${ChronoUnit.DAYS.between(orderDate, dispatchDate)}"
println "Due by          : ${orderDate.plusDays(7)}"

// java.util classes work the same way
def batchId = UUID.randomUUID().toString().take(8)
println "Batch id        : ${batchId}"

// java.lang.Math, no import needed
println "Larger value    : ${Math.max(17, 42)}"
