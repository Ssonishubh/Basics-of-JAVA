import java.util.Scanner;

import java.util.Scanner;
public class GreatestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of Length of four sides of rectangle");
        System.out.println("N1");
        float f1 = sc.nextFloat();
        System.out.println("N2");
        float f2 = sc.nextFloat();
        System.out.println("N3");
        float f3 = sc.nextFloat();

        if(f1 > f2 && f1 >=f3){
            System.out.println("Greater Number is = "+f1);
        }
        else if (f2 >= f3){
            System.out.println("Greater Number is = "+f2);
        }
        else{
            System.out.println("Greater Number is = "+f3);
        }
    }
}
