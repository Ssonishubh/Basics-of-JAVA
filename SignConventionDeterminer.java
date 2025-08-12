import java.util.Scanner;
public class SignConventionDeterminer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        int n = sc.nextInt();

        if (n == 0){
            System.out.println("Your Number is Zero");
        }
        else if (n > 0){
            System.out.println("Your Number is Possitive");
        }
        else  {
            System.out.println("Your Number is Negative");
        }

    }
}
