import java.util.Scanner;

public class OddEvenByBitwise {
    public static void main(String[] args) {
        System.out.println("enter your No");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();


        if((n & 1) == 0){
            System.out.println("EVEN");
        }
        else{
            System.out.println("ODD");
        }





    }
}


