import java.util.Scanner;
public class Root {
    public static void main(String[] args) {
        System.out.println("Enter Your Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
       double root = Math.sqrt(num);
        System.out.println(root);
    }
}