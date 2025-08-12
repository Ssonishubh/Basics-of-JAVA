import java.util.Scanner;
public class TableOfNumber {
    public static void main(String[] args) {
        System.out.println("Welcome to Table maker \n Enter your Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        Table(num);
        }

    public static void Table(int num) {
        int a=1;
        while (a<11) {
            System.out.println(num + "x" + a + "=" + num * a);
            a = a + 1;
        }

    }

}
