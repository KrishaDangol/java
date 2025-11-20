
/**
 * Write a description of class DataTypeInspector here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DataTypeInspector
{
    public static void main(String[] args) {
        byte aByte = 100;
        short aShort = 5000;
        int anInt = 75000;
        long aLong = 15000000000L;
        float aFloat = 234.5f;
        double aDouble = 12345.6789;
        char aChar = 'A';
        boolean aBoolean = true;
        System.out.println("--- Java Primitive Data Types ---");
        System.out.println("byte:    " + aByte);
        System.out.println("short:   " + aShort);
        System.out.println("int:     " + anInt);
        System.out.println("long:    " + aLong);
        System.out.println("float:   " + aFloat);
        System.out.println("double:  " + aDouble);
        System.out.println("char:    " + aChar);
        System.out.println("boolean: " + aBoolean);
    }
}