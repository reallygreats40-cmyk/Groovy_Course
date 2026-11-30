// S01_HelloJvm.groovy
// Groovy runs on the Java Virtual Machine (JVM). This script reports
// the versions in use and shows that a script is compiled to a JVM class.

println "Groovy version : ${GroovySystem.version}"
println "Java version   : ${System.getProperty('java.version')}"

// Every script is compiled into a class that extends groovy.lang.Script
println "Script class   : ${this.class.name}"
println "Superclass     : ${this.class.superclass.name}"

// Values in Groovy are ordinary Java objects
def quantity = 42
def region = 'North'
def price = 19.99
println "42 is a        : ${quantity.class.name}"
println "'North' is a   : ${region.class.name}"
println "19.99 is a     : ${price.class.name}"
