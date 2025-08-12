
import java.util.Scanner;
public class CheakingPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int a = sc.nextInt();
        boolean prime = prime(a);

        if(prime){
            System.out.println("Your number is a Prime number");
        }
        else{
            System.out.println("Your number is not a Prime number");
        }
    }



    public static boolean prime(int a){
      int i = 2;

      while(i<a) {
          if (a % i == 0) {
              return false;
          }
          i++;
      }
        return true ;
    }

}
