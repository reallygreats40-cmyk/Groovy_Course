// S35_Sets.groovy
// A Set holds each value at most once: use it for distinct values
// and for comparing two groups of ids.

def channels = ['online', 'store', 'online', 'phone', 'online'] as Set
println "distinct channels: ${channels}  (${channels.size()})"

println channels.add('store')        // false: already present
println channels.add('mobile')       // true: added
println "contains phone? ${'phone' in channels}"

// Comparing customers seen this week with customers on file
def thisWeek = ['C001', 'C002', 'C003', 'C005'] as Set
def onFile   = ['C001', 'C002', 'C003', 'C004'] as Set
println "new customers     : ${thisWeek - onFile}"
println "not seen this week: ${onFile - thisWeek}"
println "in both           : ${thisWeek.intersect(onFile)}"
println "all customers     : ${thisWeek + onFile}"

// A TreeSet keeps its values sorted
def sortedIds = new TreeSet(['T010', 'T002', 'T007'])
println "sorted ids: ${sortedIds}"
