// Solution01_Environment.groovy
// Activity 1: Check your Groovy environment before working with data.

// Step 1: Print the Groovy and Java versions
println "Groovy version    : ${GroovySystem.version}"
println "Java version      : ${System.getProperty('java.version')}"

// Step 2: Print the operating system name
println "Operating system  : ${System.getProperty('os.name')}"

// Step 3: Print the working directory (used to resolve relative paths)
println "Working directory : ${new File('.').canonicalPath}"

// Step 4: Print the class name and superclass of this script
println "Script class      : ${this.class.name} extends ${this.class.superclass.name}"

// Step 5: Check that the data file exists and report its size in bytes
def dataFile = new File('data/orders.csv')
println "Data file found?  : ${dataFile.exists()}"
println "Data file size    : ${dataFile.exists() ? dataFile.length() + ' bytes' : 'n/a'}"
