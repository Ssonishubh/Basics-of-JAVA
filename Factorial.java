import java.util.Scanner;
public class Factorial{
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter number to find te Factorial(!)");
        int num = sc.nextInt();
        long mul = Multiple(num);
        System.out.println("Your Factorial is = "+mul);
    }

    public static long Multiple(int num){
        long mul = 1;
        int i = num ;
        while(i!=0){
            mul = mul * i;
            i = i-1;

        }
        return mul;
    }
}