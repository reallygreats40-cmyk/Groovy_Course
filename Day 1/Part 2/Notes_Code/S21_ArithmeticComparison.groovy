// S21_ArithmeticComparison.groovy
// Arithmetic and comparison operators, as used on data values.

def qty = 7, price = 2.50
println "${qty + 3}  ${qty - 3}  ${qty * price}  ${qty / 2}"   // 10  4  17.50  3.5
println "${qty.intdiv(2)}  ${qty % 2}  ${2 ** 10}"            // 3  1  1024

// == compares VALUES (Groovy calls equals or compareTo for you)
println 2.50 == 2.5                  // true  (Java's equals() would say false)
println '1004' == 1004               // false: text is not a number
println '1004'.toInteger() == 1004   // true: convert first, then compare

// is() checks whether two variables refer to the SAME object
def a = new String('North'), b = new String('North')
println "a == b: ${a == b}, a.is(b): ${a.is(b)}"

// <, <=, >, >= work on numbers, strings and dates
println 'Apple' < 'Banana'                                // true (alphabetical)
println java.time.LocalDate.parse('2026-11-02') < java.time.LocalDate.parse('2026-11-05')

// <=> (spaceship) returns -1, 0 or 1: the basis of sorting
println "${3 <=> 7}  ${7 <=> 7}  ${9 <=> 7}"             // -1  0  1
println "${'East' <=> 'West'}"                            // -1
