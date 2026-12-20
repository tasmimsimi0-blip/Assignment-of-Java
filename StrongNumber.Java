// 5. Strong Number  (StrongNumber.java)
import java.util.Scanner;
public class StrongNumber {
    static int fact(int n) {
        int f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), temp = n, sum = 0;
        while (temp > 0) {
            sum += fact(temp % 10);
            temp /= 10;
        }
        System.out.println(sum == n ? "Strong number" : "Not a strong number");
    }
}