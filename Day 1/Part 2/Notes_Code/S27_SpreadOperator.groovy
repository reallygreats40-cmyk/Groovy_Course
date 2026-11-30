// S27_SpreadOperator.groovy
// *. applies a method or property to EVERY element of a list
// and returns a new list of the results.

def fields = ' C001 ,  acme ltd , north , 5000 '.split(',')
println fields*.trim()                        // [C001, acme ltd, north, 5000]
println fields*.trim()*.toUpperCase()         // chain several steps

// Spread is null-safe: null elements stay null instead of failing
def emails = ['ACCOUNTS@ACME.EXAMPLE', null, 'Sales@Delta.example']
println emails*.toLowerCase()                 // [accounts@acme.example, null, sales@delta.example]

// Reading a property from every element
def files = [new File('data/sales.csv'), new File('data/missing.csv')]
println files*.name                           // [sales.csv, missing.csv]
println files*.exists()                       // [true, false]

// Unpacking a list into separate method arguments with *
def parts = ['%-6s|%5s', 'C001', '5000']
println String.format(*parts)                 // C001  | 5000
