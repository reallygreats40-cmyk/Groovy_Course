// S77_AbstractClasses.groovy
// An abstract class is a partial design: it cannot be created directly,
// and it declares abstract methods that every subclass MUST implement.

abstract class ReportSection {
    String title
    // A "template method": the overall steps are fixed here ...
    String render(List<Map> rows) {
        def line = '-' * 36
        [title.toUpperCase(), line, body(rows), ''].join('\n')
    }
    // ... and the varying step is left to subclasses
    abstract String body(List<Map> rows)
}

class CountSection extends ReportSection {
    String body(List<Map> rows) { "rows: ${rows.size()}" }
}
class RegionSection extends ReportSection {
    String body(List<Map> rows) {
        rows.countBy { it.region }.collect { k, v -> "${k.padRight(8)} ${v}" }.join('\n')
    }
}
class TotalSection extends ReportSection {
    String body(List<Map> rows) {
        def priced = rows.findAll { it.quantity }
        "revenue: ${priced.sum { it.quantity.toInteger() * it.unit_price.toBigDecimal() }}"
    }
}

def lines = new File('data/sales.csv').readLines()
def header = lines[0].split(',') as List
def rows = lines.drop(1).collect { line ->
    [header, line.split(',', -1) as List].transpose().collectEntries()
}

List<ReportSection> report = [new CountSection(title: 'Summary'),
                              new RegionSection(title: 'Orders by region'),
                              new TotalSection(title: 'Totals')]
report.each { print it.render(rows) + '\n' }

// new ReportSection(title: 'x')   // compile error: You cannot create an instance
//                                  // from the abstract class 'ReportSection'.
