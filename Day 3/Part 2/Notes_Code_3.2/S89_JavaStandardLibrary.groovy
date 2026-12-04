// S89_JavaStandardLibrary.groovy
// Every Java class can be used from Groovy: import it and call it as in Java.
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.DayOfWeek
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.format.ResolverStyle
import java.time.temporal.ChronoUnit
import java.nio.file.Files
import java.nio.file.Path
import java.nio.charset.StandardCharsets

// Groovy imports these automatically: java.lang, java.util, java.io, java.net,
// java.math.BigDecimal, java.math.BigInteger, groovy.lang and groovy.util.

// 1. java.time: dates, formats and differences
def today = LocalDate.of(2026, 11, 10)
def due = LocalDate.parse('03/12/2026', DateTimeFormatter.ofPattern('dd/MM/yyyy'))
println "due ${due} is a ${due.dayOfWeek}, ${ChronoUnit.DAYS.between(today, due)} days away"
println "next Monday: ${today.with(java.time.temporal.TemporalAdjusters.next(DayOfWeek.MONDAY))}"
// Pitfall: by default an impossible day is quietly adjusted; STRICT with 'uuuu' refuses it
println "default: ${LocalDate.parse('31/11/2026', DateTimeFormatter.ofPattern('dd/MM/yyyy'))}"
def strict = DateTimeFormatter.ofPattern('dd/MM/uuuu').withResolverStyle(ResolverStyle.STRICT)
try { LocalDate.parse('31/11/2026', strict) }
catch (DateTimeParseException e) { println "strict : refused" }
def stamp = LocalDateTime.parse('2026-11-09T18:00:00')
println "timestamp: ${stamp.format(DateTimeFormatter.ofPattern('d MMM yyyy HH:mm'))}"

// 2. Getters become properties: due.dayOfWeek calls due.getDayOfWeek()
println "month ${due.month}, monthValue ${due.monthValue}, leapYear ${due.leapYear}"

// 3. java.nio.file: modern file handling
def dir = Path.of('output')
Files.createDirectories(dir)
def file = dir.resolve('dates.txt')
def lines = ["today,${today}", "due,${due}"].collect { it.toString() }
Files.write(file, lines, StandardCharsets.UTF_8)
println "lines: ${Files.readAllLines(file)}, size ${Files.size(file)} bytes"
def names = Files.list(Path.of('data')).map { it.fileName.toString() }.sorted().toList()
println "data files: ${names}"

// 4. java.math and java.util classes work the same way
println "rounded: ${new BigDecimal('2.675').setScale(2, java.math.RoundingMode.HALF_EVEN)}"
println "UUID length: ${UUID.randomUUID().toString().length()}"
