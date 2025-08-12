import java.util.Scanner;
public class LCM {
    public static void main(String[] args) {
        System.out.println("Enter your number");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 =sc.nextInt();
        int div = lcm(num1,num2);
        System.out.println("Your LCM is = "+div);

    }
    public static int lcm(int num1 ,int num2) {

        int i = 1;
        while (true) {  //true for infinite loop
            int div = num1 * i;
            if (div % num2 == 0) {
                return div; //exit
            }
            i++;
        }
    }
}
