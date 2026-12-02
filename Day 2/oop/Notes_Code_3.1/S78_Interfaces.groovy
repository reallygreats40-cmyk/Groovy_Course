// S78_Interfaces.groovy
// An interface is a contract: a list of methods a class promises to provide.
// A class can implement SEVERAL interfaces (but extend only one class).

interface RowExporter {
    String export(List<Map> rows)
    default String fileExtension() { 'txt' }            // default method (Groovy 3+)
}
interface Named {
    String getName()
}

class CsvRowExporter implements RowExporter, Named {
    String getName() { 'CSV' }
    String fileExtension() { 'csv' }
    String export(List<Map> rows) {
        ([rows[0].keySet().join(',')] + rows.collect { it.values().join(',') }).join('\n')
    }
}
class FixedWidthExporter implements RowExporter, Named {
    String getName() { 'Fixed width' }
    String export(List<Map> rows) {
        rows.collect { r -> r.values().collect { it.toString().padRight(8) }.join('') }.join('\n')
    }
}

// A method that accepts ANY RowExporter: it depends on the contract, not on a class
void save(RowExporter exporter, List<Map> rows) {
    def label = exporter instanceof Named ? exporter.name : 'unnamed'
    println "== ${label} (.${exporter.fileExtension()})"
    println exporter.export(rows)
}

def rows = [[id: '1001', region: 'North', total: '10.00'],
            [id: '1002', region: 'South', total: '19.99']]
save(new CsvRowExporter(), rows)
save(new FixedWidthExporter(), rows)

// A closure can stand in for a one-method interface (return a String, not a GString)
save({ List<Map> r -> "${r.size()} rows".toString() } as RowExporter, rows)
