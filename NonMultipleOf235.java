import java.util.Scanner;
public class NonMultipleOf235 {
    public static void main(String[] args) {
        System.out.println("enter non multiple of 2 & 3 to get password");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Error");
        } else {
            if (n % 3 == 0) {
                System.out.println("Error");
            } else {
                System.out.println("Password");
            }

        }
    }
}