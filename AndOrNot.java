import java.util.Scanner;
public class AndOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = sc.nextInt();

        //Or
        if (num == 10 || num == 20) {
            System.out.println("10 or 20");
        }
            //And or Not
         else if (num == 100 && num != 10 && num !=20) {
            System.out.println("100 and not equal 10");
        }
        else {
            System.out.println(num);
        }
    }
    }