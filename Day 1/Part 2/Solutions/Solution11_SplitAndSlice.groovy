// Solution11_SplitAndSlice.groovy
// Activity 11: Split records safely and take parts of strings.

def line = 'C004,DELTA FOODS,sales@delta.example, ,EH1 1YZ,east,0'
def shortLine = 'C003,corner   shop,info@cornershop.example,07700900789,m11ae,south,'

// Step 1: Compare split(','), split(',', -1) and tokenize(',')
println "split       : ${shortLine.split(',').size()} fields"
println "split -1    : ${shortLine.split(',', -1).size()} fields"
println "tokenize    : ${shortLine.tokenize(',').size()} fields"

// Step 2: Unpack the first three fields of line with multiple assignment
def (id, name, email) = line.split(',', -1)
println "id=${id} name=${name} email=${email}"

// Step 3: Split the email into user and domain on the first '@'
def (user, domain) = email.split('@', 2)
println "user=${user} domain=${domain}"

// Step 4: Take parts of the postcode: outward code (before the space)
//         and the last three characters (inward code)
def postcode = line.split(',', -1)[4]
println "outward=${postcode.split(' ')[0]} inward=${postcode[-3..-1]}"

// Step 5: Use the numeric part of the id: drop the letter and convert
def idNumber = id.drop(1).toInteger()
println "id number=${idNumber}, next id=C${(idNumber + 1).toString().padLeft(3, '0')}"
