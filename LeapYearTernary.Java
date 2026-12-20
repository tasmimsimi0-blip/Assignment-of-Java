// 25. Leap Year (Ternary operator)  (LeapYearTernary.java)
import java.util.Scanner;
public class LeapYearTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int y = sc.nextInt();
        String result = ((y % 4 == 0 && y % 100 != 0) || y % 400 == 0)
                ? "Leap year" : "Not a leap year";
        System.out.println(y + " : " + result);
    }
}