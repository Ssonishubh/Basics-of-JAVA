import java.util.Scanner;

public class Palendrome {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter Your Number :");
        long a = sc.nextLong();
        boolean rev = isPD(a);
       if (rev){
           System.out.println("Your number is Palendrome number");
       }

       else {
           System.out.println("Not a palendrome number");
       }
    }

    public static boolean isPD(Long a){
        long mul = 0;
        long copy = a;
        long rem = 0;
        while(a>0){
            rem = a % 10;
            mul = (mul * 10) + rem;
            a = a / 10;
        }
        return mul == copy;
    }
}
