import java.util.Scanner;

public class shubh {
        public static void main(String[] args) {
            System.out.println("Enter your number");
            Scanner sc = new Scanner(System.in);
            int num1 = sc.nextInt();

            int gcd = gcd(num1);
            System.out.println(gcd);

        }
        public static int gcd(int num1 ) {
          int digits = 0;
          while(num1>0){
              digits++;
              num1 = num1 / 10;
          }
            return digits;
        }
}


