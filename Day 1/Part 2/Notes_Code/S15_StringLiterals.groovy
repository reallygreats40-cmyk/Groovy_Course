// S15_StringLiterals.groovy
// Groovy has several string literals. Choose by what the text contains.

def region  = 'North'                       // single quotes: plain java.lang.String
def message = "Orders from ${region}"       // double quotes: interpolated GString
println "${region.class.simpleName} | ${message.class.simpleName}"

// Escapes work in both: \t tab, \n new line, \\ backslash, \' and \"
println 'Path: C:\\data\\sales.csv\tTab\tseparated'

// Triple quotes keep line breaks: useful for SQL, headers and templates
def sql = """\
SELECT region, SUM(quantity)
FROM sales
WHERE region = '${region}'
GROUP BY region"""
println sql

// Choose the quotes that avoid escaping: an apostrophe inside double quotes,
// double quotes inside single quotes
println "Customer: O'Brien & Sons"
println 'Status: "on hold"' 
