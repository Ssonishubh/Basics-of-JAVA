import java.util.Scanner;
public class FloatProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        float f1 = sc.nextFloat();
        System.out.println("Enter second number");
        float f2 = sc.nextFloat();

        System.out.println("Your answer is");
        float product = f1*f2;
        System.out.println(product);
    }
}
