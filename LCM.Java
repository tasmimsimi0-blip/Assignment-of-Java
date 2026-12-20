// 27. LCM  (LCM.java)
import java.util.Scanner;
public class LCM {
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        int lcm = (a / gcd(a, b)) * b;
        System.out.println("LCM of " + a + " and " + b + " = " + lcm);
    }
}