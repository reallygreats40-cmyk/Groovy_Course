// S05_WhereAmI.groovy
// Relative paths such as 'data/sales.csv' are resolved against the
// WORKING DIRECTORY, not the folder that contains the script.

def workingDir = new File('.').canonicalPath
println "Working directory : ${workingDir}"

def input = new File('data/sales.csv')
println "Looking for       : ${input.absolutePath}"
println "File exists?      : ${input.exists()}"

if (!input.exists()) {
    System.err.println "Not found. In Eclipse, check Run > Run Configurations >"
    System.err.println "Arguments > Working directory (default is the project folder)."
}
