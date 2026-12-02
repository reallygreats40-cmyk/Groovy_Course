// DataUtils.groovy
// A shared class in its own file. Any script in the same Eclipse project
// can use it, because Eclipse compiles all project files together.
class DataUtils {
    static List<Map> readCsv(String path) {
        def lines = new File(path).readLines()
        def header = lines[0].split(',') as List
        lines.drop(1).collect { line -> [header, line.split(',', -1)*.trim()].transpose().collectEntries() }
    }
    static BigDecimal toMoney(String text) {
        text?.isBigDecimal() ? text.toBigDecimal() : null
    }
}
