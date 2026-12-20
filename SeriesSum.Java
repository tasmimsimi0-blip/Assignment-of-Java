// 20. Series: 1 + 2/4 + 3/8 + 4/16 + ... + n/2^n  (SeriesSum.java)
import java.util.Scanner;
public class SeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        double sum = 0;
        // Term k = k / 2^k  (1/2 is the true first term; the sheet writes it as "1")
        // Following the sheet: first term is 1, then k/2^k for k = 2..n
        sum = 1;
        for (int k = 2; k <= n; k++) {
            sum += k / Math.pow(2, k);
        }
        System.out.println("Sum = " + sum);
    }
}