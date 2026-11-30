// S18_SplitAndSlice.groovy
// Breaking text into fields, and taking parts of a string.

def line = '1006,2026-11-04,West,Widget,,2.50'

println line.split(',').size()          // 6: empty middle field kept
println 'a,b,,'.split(',').size()       // 2: trailing empty fields dropped!
println 'a,b,,'.split(',', -1).size()   // 4: -1 keeps every field
println line.tokenize(',').size()       // 5: tokenize drops ALL empty fields

// Indexing and ranges on a String
def date = '2026-11-04'
println date[0..3]                      // 2026  (characters 0 to 3)
println date[5..6]                      // 11
println date[-2..-1]                    // 04    (counting from the end)
println date.take(7)                    // 2026-11
println date.drop(5)                    // 11-04

// Splitting on the first separator only
def note = 'WARN: missing quantity: order 1006'
def (level, detail) = note.split(': ', 2)
println "level=${level} detail=${detail}"
