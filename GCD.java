import java.util.Scanner;
public class GCD {
    public static void main(String[] args) {
        System.out.println("Enter your number");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 =sc.nextInt();
        int gcd = gcd(num1,num2);
        System.out.println("Your GCD is = "+gcd);

    }
    public static int gcd(int num1 ,int num2) {
        int gcd=1;
        int i =1;
        int least = least(num1 , num2);
        while (least>=i) {
            if (num1 % i ==0 && num2 % i == 0){
                gcd = i;
            }
            i++;
        }
        return gcd;
    }

    public static int least(int num1 ,int num2) {
        if (num1 <= num2) {
            return num1;

        }
        else {
            return num2;
        }
    }

}
