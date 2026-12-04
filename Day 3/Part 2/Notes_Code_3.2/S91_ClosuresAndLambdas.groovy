// S91_ClosuresAndLambdas.groovy
// Java APIs that expect a functional interface (Comparator, Function, Predicate...)
// accept a Groovy closure. Java-style lambdas also work in Groovy 3 and later.
import java.util.function.Function
import java.util.function.Predicate
import java.util.function.ToDoubleFunction
import java.util.stream.Collectors

def readings = [[station: 'ST01', temp: 8.5], [station: 'ST02', temp: 9.0], [station: 'ST01', temp: 7.1],
                [station: 'ST02', temp: 7.8], [station: 'ST01', temp: 6.4]]

// 1. A closure where Java expects a Comparator
def sorted = new ArrayList(readings)
sorted.sort({ a, b -> b.temp <=> a.temp } as Comparator)
println "warmest first: ${sorted*.temp}"

// 2. Functional interfaces can be assigned closures or lambdas
Function<BigDecimal, BigDecimal> toF = { c -> c * 9 / 5 + 32 }
Predicate<Map> cold = r -> r.temp < 7.5                    // Java lambda syntax
println "8.5 C = ${toF.apply(8.5)} F; cold readings: ${readings.findAll { cold.test(it) }*.temp}"

// 3. Java streams work from Groovy, with closures as the stage functions
def meanByStation = readings.stream()
        .collect(Collectors.groupingBy({ it.station } as Function,
                 Collectors.averagingDouble({ it.temp as double } as ToDoubleFunction)))
println "stream mean: ${meanByStation}"

// 4. Usually the GDK equivalent is shorter
def gdkMean = readings.groupBy { it.station }.collectEntries { k, v -> [k, v.sum { it.temp } / v.size()] }
println "GDK mean:    ${gdkMean}"

// 5. Optional from Java APIs
def first = readings.stream().filter { it.temp > 8.8 }.findFirst()
println "first above 8.8: ${first.map { it.station }.orElse('none')}"
