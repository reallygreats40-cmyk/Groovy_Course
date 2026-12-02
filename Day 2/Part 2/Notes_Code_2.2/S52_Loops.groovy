// S52_Loops.groovy
// Loop forms, and leaving or skipping iterations.

// for-in (lists, ranges, maps) and the classic counting for
for (r in ['North', 'South']) print "${r} "
for (int i = 0; i < 10; i += 4) print "i=${i} "
println()

// while: repeat while a condition holds (the number of passes is not known)
def balance = 1000.00, months = 0
while (balance > 0) { balance -= 275.00; months++ }
println "paid off after ${months} months, last balance ${balance}"

// do-while (Groovy 3+): the body always runs at least once
def attempts = 0
do { attempts++ } while (attempts < 3)
println "attempts: ${attempts}"

// break leaves the loop; continue skips to the next pass
def ids = ['1001', '1002', 'END', '1003']
for (id in ids) {
    if (id == 'END') break
    if (id == '1002') continue
    println "processing ${id}"
}

// A label lets break / continue act on an OUTER loop
def grid = [[1, 2, 3], [4, -1, 6], [7, 8, 9]]
search:
for (row in grid) {
    for (cell in row) {
        if (cell < 0) { println "negative value found: ${cell}"; break search }
    }
}
