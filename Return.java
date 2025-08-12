import java.util.Scanner;
public class Return {

    public static void main(String[] args) {

        Shubham();

        int a = Number();

        int b = Number();

        int sum = a + b;
        System.out.println("Your Answer is = " + sum);

    }

    public static int Number() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = sc.nextInt();
        return num;


    }

    public static void Shubham() {
        System.out.println("Welcome to sum Calculator");
    }

}