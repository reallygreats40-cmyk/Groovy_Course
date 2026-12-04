// S90_JavaTypesAndCollections.groovy
// Groovy collections ARE Java collections; a few rules differ from Java.

// 1. List and map literals create Java objects
def list = [3, 1, 2]
def map = [b: 2, a: 1]
// ArrayList and LinkedHashMap (a LinkedHashMap keeps insertion order)
println "${list.getClass().name}, ${map.getClass().name}"
def tree = new TreeMap(map)                                     // any Java collection class works
println "TreeMap sorts keys: ${tree}"

// 2. Arrays: Groovy uses [] for lists, so ask for an array with 'as' or a type
String[] names = ['Ada', 'Ben']
int[] counts = [1, 2, 3] as int[]
println "array types: ${names.getClass().simpleName}, ${counts.getClass().simpleName}"
println "Arrays.toString: ${Arrays.toString(counts)}"
println "split gives an array: ${'a,b,c'.split(',').getClass().simpleName}"

// 3. Characters: single quotes give a String, so convert when Java needs a char
char c = 'x'
println "char: ${c}, ${(c as int)}, ${'x' as char == c}"

// 4. == means equals() in Groovy; use is() for identity (Java's ==)
def s1 = new String('North'), s2 = new String('North')
println "s1 == s2: ${s1 == s2}, s1.is(s2): ${s1.is(s2)}"

// 5. Numbers: decimals are BigDecimal, integer division needs intdiv
println "1.1 + 2.2 = ${1.1 + 2.2} (${(1.1 + 2.2).getClass().simpleName})"
println "as Java doubles: ${1.1d + 2.2d}"
println "7 / 2 = ${7 / 2}, 7.intdiv(2) = ${7.intdiv(2)}"

// 6. Java methods that need a collection accept Groovy lists and maps directly
println "Collections.max: ${Collections.max(list)}"
println "unmodifiable: ${Collections.unmodifiableList(list)}"
