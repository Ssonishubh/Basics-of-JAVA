import java.util.Scanner;



public class SumOfBreakNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number");
       int num =  sc.nextInt();
       int sum = Breaksum(num);
        System.out.println("Sum of numbers is "+sum);
    }

    public static int Breaksum(int num) {
        int sum = 0 ;
        int rem = 0 ;
        while (num > 0){
            rem = num % 10;
            sum = sum + rem;
            num =num / 10;
            }
            return sum;
        }

                }
