// 24. Use of Shift Operators  (ShiftOperators.java)
public class ShiftOperators {
    public static void main(String[] args) {
        int a = 16, b = -16;
        System.out.println("a << 2  = " + (a << 2));   // left shift
        System.out.println("a >> 2  = " + (a >> 2));   // signed right shift
        System.out.println("b >> 2  = " + (b >> 2));   // keeps sign
        System.out.println("b >>> 2 = " + (b >>> 2));  // unsigned right shift
    }
}