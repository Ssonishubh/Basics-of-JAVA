import java.util.Scanner;
public class OddEven {
    public static void main(String[] args) {
        System.out.println("enter your No");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if( n % 2 == 0 )
        {
            System.out.println("EVEN");
        }
        else
        {
            System.out.println("ODD");
        }
    }
}

