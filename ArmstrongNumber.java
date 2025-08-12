import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number");
        int num = sc.nextInt();

        boolean Armstrong = Armstrong(num);
        if (Armstrong){
            System.out.println("Yes your number is Armstrong number");
        }
        else{
            System.out.println("Your number is not Armstrong nnumber");
        }


    }

    public static boolean Armstrong(int num) {
        int Degree = Degree(num);
        int numcopy = num;
        int finalnumber = 0;
        while(num>0) {
            int lastdigit = num % 10;
            num = num / 10;

            finalnumber = finalnumber + Power(lastdigit,Degree);

        }
        return finalnumber == numcopy;
    }

    public static int Power(int num1, int num2) {
        int result = 1;
        int i = 0;
        while (i < num2) {
            result = result * num1;
            i++;
        }
        return result;
    }


    public static int Degree(int num) {
        int digit = 0;
        while (num > 0) {
            digit++;
            num = num / 10;
        }
        return digit;
    }

}


