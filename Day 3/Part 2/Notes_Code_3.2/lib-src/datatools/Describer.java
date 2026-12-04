package datatools;

/** Overloaded methods: Java chooses by declared type, Groovy by run-time type. */
public final class Describer {

    private Describer() { }

    public static String describe(Object value)  { return "an object"; }
    public static String describe(String value)  { return "a String of length " + value.length(); }
    public static String describe(Integer value) { return "an Integer"; }

    /** Java code calling the overloads: the choice is made at compile time. */
    public static String describeFromJava(Object value) { return describe(value); }
}
