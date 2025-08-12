

import java.util.Scanner;

public class ReverseofNumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Your Number :      ");
        int a = sc.nextInt();
        int rev= reverse(a);
        System.out.print("Your Reverse Number is = "+rev);

    }

    public static int reverse(int a){
        int mul = 0;
        int rem = 0;
        while(a>0){
            rem = a % 10;
            mul = (mul * 10) + rem;
            a = a / 10;
        }

        return mul;
    }
}
