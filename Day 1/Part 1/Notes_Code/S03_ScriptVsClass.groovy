// S03_ScriptVsClass.groovy
// The same task written Java-style (a class with main) and as a script.

// Java-style: a class with a static main method
class RecordCounterJavaStyle {
    static void main(String[] args) {
        String[] lines = ['1001,North', '1002,South', '1003,North'] as String[]
        System.out.println("Records: " + lines.length);
    }
}
RecordCounterJavaStyle.main()            // call it from the script

// Script style: no class, no main, no semicolons, no imports for common types
def lines = ['1001,North', '1002,South', '1003,North']
println "Records: ${lines.size()}"
