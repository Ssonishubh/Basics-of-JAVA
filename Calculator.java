import java.util.Scanner;


public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("press 1 for submission (+)");
        System.out.println("press 2 for substraction (-)");
        System.out.println("press 3 for multiplication (X) ");
        System.out.println("press 4 for division (/)");


        System.out.println("Please Select Your Operation");
        int a = sc.nextInt();

        if (a==1){
            Addition();
        }
        else if (a==2){
            Substraction();
        }
        else if (a==3){
            Multiplication();
        }
        else if (a==4){
            Division();
        }
        else{
            System.out.println("Invalid");
        }


    }













    public static void Division(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        int d = a/b;
        System.out.println("Your answer is");
        System.out.println(d);
    }



    public static void Addition(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        int d = a+b;
        System.out.println("Your answer is");
        System.out.println(d);
    }


    public static void Substraction(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        int d = a-b;
        System.out.println("Your answer is");
        System.out.println(d);
    }


    public static void Multiplication(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        int d = a*b;
        System.out.println("Your answer is");
        System.out.println(d);
    }

}
