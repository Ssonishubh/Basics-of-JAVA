import java.util.Scanner;
public class Shorthand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 5;


        System.out.println("5+");
        int x1 = sc.nextInt();
        //a = a + x1;
        a += x1; //sjortcut
        System.out.println(a);

        System.out.println("*");
        int x2 = sc.nextInt();
        //a = a * x2;
        a *= x2;
        System.out.println(a);

        System.out.println("/");
        int x3 = sc.nextInt();
        //a = a / x3;
        a /= x3;
        System.out.println(a);

        System.out.println("-");
        int x4 = sc.nextInt();
        //a = a - x4;
        a -= x4;
        System.out.println(a);

    }
}
