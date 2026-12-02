// S51_Switch.groovy
// Groovy's switch can match far more than equal values.

def describe(value) {
    switch (value) {
        case null:                 return 'missing'
        case ~/\d{4}/:             return 'four-digit id'        // regex
        case ['Y', 'N']:           return 'yes/no flag'          // any value in a list
        case 1..9:                 return 'single digit'         // integer range
        case String:               return 'other text'           // class
        case { it > 1000 }:        return 'large number'         // closure: true = match
        default:                   return 'other number'
    }
}
for (v in [null, '1004', 'Y', 7, 'North', 2500.00, 42.5]) println "${v} -> ${describe(v)}"

// Classic form: without break, execution FALLS THROUGH to the next case
def category = 'Meals', notes = []
switch (category) {
    case 'Meals':
        notes << 'receipt over 25'
    case 'Travel':
        notes << 'manager approval'
        break
    default:
        notes << 'standard'
}
println "${category}: ${notes}"

// Switch expression (Groovy 4+): arrows, no fall-through, returns a value
def limit = switch (category) {
    case 'Meals'                -> 50
    case ['Travel', 'Training'] -> 500
    default                     -> 0
}
println "limit for ${category}: ${limit}"
