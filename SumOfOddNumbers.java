
import java.util.Scanner;
public class SumOfOddNumbers {
    public static void main(String[] args) {
        System.out.println("Enter an ODD number for SUM");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = OddSum(num);
        System.out.println("Odd sum till "+num+" is = "+sum);
    }

    public static int OddSum(int num) {
        int sum=0;
        int i=1;
        while(i<=num){
            sum = sum+i;
            i = i+2;

        }
        return sum;
    }
}
