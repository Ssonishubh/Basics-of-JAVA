import java.util.Scanner;
class Arithematicopt {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first number");
        int a = sc.nextInt();
        System.out.println("Enter your second number");
        int b = sc.nextInt();

        System.out.println("Enter The Operation");
        System.out.println("press 1 for submission (+)");
        System.out.println("press 2 for substraction (-)");
        System.out.println("press 3 for multiplication (X) ");
        System.out.println("press 4 for division (/)");
        System.out.println("press 5 for reminder (%)");

        int c = sc.nextInt();

        if (c==1){
            int d = a+b;
            System.out.println("Your answer is");
            System.out.println(d);
        }
        if (c==2){
            int d = a-b;
            System.out.println("your answer is");
            System.out.println(d);
        }
        if (c==3){
            int d = a*b;
            System.out.println("your answer is");
            System.out.println(d);
        }
        if (c==4){
            int d = a/b;
            System.out.println("your answer is");
            System.out.println(d);
        }
        if (c==5){
            int d = a%b;
            System.out.println("your answer is");
            System.out.println(d);
        }
    }
}