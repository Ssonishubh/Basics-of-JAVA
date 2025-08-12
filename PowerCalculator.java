import java.util.Scanner;
public class PowerCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your number");
        float n = sc.nextFloat();
        System.out.println("Enter power");
        int p = sc.nextInt();

        double s = Math.pow((n),p);
        System.out.println("Your Answer is\n"+s);

    }
}
