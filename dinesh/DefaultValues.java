package dinesh;
public class DefaultValues {
    int intValue;
    boolean boolValue;
    double doubleValue;
    char charValue;
    String stringValue;  // reference type

    public void printDefaults() {
        System.out.println("int default: " + intValue);
        System.out.println("boolean default: " + boolValue);
        System.out.println("double default: " + doubleValue);
        System.out.println("char default (ASCII code): " + (int) charValue);
        System.out.println("char default (as char): '" + charValue + "'");
        System.out.println("String default: " + stringValue);
    }

    public static void main(String[] args) {
        DefaultValues dv = new DefaultValues();
        dv.printDefaults();
    }
}
