// 21. Password (do-while)  (PasswordCheck.java)
import java.util.Scanner;
public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correct = "java123";
        String input;
        do {
            System.out.print("Enter password: ");
            input = sc.nextLine();
            if (!input.equals(correct)) System.out.println("Wrong password, try again.");
        } while (!input.equals(correct));
        System.out.println("Access granted!");
    }
}