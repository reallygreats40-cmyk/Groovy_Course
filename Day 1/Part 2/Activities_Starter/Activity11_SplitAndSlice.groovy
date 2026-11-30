// Activity11_SplitAndSlice.groovy
// Activity 11: Split records safely and take parts of strings.

def line = 'C004,DELTA FOODS,sales@delta.example, ,EH1 1YZ,east,0'
def shortLine = 'C003,corner   shop,info@cornershop.example,07700900789,m11ae,south,'

// Step 1: Compare split(','), split(',', -1) and tokenize(',') on shortLine
// TODO: print the number of fields each one returns


// Step 2: Unpack the first three fields of line with multiple assignment
// TODO: def (id, name, email) = line.split(',', -1)


// Step 3: Split the email into user and domain on the first '@'
// TODO: def (user, domain) = email.split('@', 2)


// Step 4: Take parts of the postcode (field 4): outward code (before the
//         space) and the last three characters (inward code)
// TODO: postcode.split(' ')[0]   and   postcode[-3..-1]


// Step 5: Use the numeric part of the id: drop the letter and convert
// TODO: def idNumber = id.drop(1).toInteger()
// TODO: print the next id, e.g. C005, using padLeft(3, '0')

