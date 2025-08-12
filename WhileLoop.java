import java.sql.SQLOutput;
import java.util.Scanner;

public class WhileLoop
{
    public static void main(String[] args) {
        int a = 0 ; //initializatiom
        while ( a<=10) { //condition
            System.out.println(a); //actual work
            a= a+1; //updating the condition
        }

        System.out.println("reverse");
        int b = 10;
        while (b>=0){
            System.out.println(b);
            b = b-1;
        }

        System.out.println("Taking Multiple Input");
        Scanner sc = new Scanner(System.in);
        int n = 0;
        while(n<5){
            int input = sc.nextInt();
            System.out.println("Your number is = "+input);
            n = n+1;
        }

    }
}
