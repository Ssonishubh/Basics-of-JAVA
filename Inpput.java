
import java.util.Scanner;
public class Inpput {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter your name =>");
        String name = sc.nextLine();

        System.out.println("Enter your age =>");
        int age = sc.nextInt();

        System.out.println("Enter your 12th marks =>");
        double marks10 = sc.nextDouble();

        System.out.println("Enter your 10th marks =>");
        float marks12 = sc.nextFloat();

        System.out.println("Enter next");
        String b = sc.next();

        System.out.println("*****"+name+"*****");
        System.out.println(age);
        System.out.println(marks12);
        System.out.println(marks10);
        System.out.println(b);

    }
}