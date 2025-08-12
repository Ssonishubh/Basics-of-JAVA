import java.util.Scanner;

public class StarsByLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("press 1");
        System.out.println("press 2");
        System.out.println("press 3");
        System.out.println("press 4");


        System.out.println("Please Select Your Operation");
        int a = sc.nextInt();

        if (a==1){
            a();
        }
        else if (a==2){
            b();
        }
        else if (a==3){
            c();
        }
        else if (a==4){
            d();
        }
        else{
            System.out.println("Invalid");
        }


    }













    public static void a(){

        int row = 0;
        while (row < 5) {

            System.out.print("*");
            int i = 0;

            while (i < row) {
                System.out.print(" *");
                i++;
            }
            System.out.println();
            row++;
        }
    }



    public static void b(){
        int n =5;
        int m =6;
        for (int i=1;i<=n;i++){
            for (int j=1;j<=m;j++){
                //or means ||
                if (i>j){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                } }
            System.out.println("");

        }
    }


    public static void c(){
        int n =4;
        for (int i=1;i<=n;i++){
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }

            System.out.println("");
        }
    }


    public static void d() {
        int n = 4;
        for (int i = n; i <= n; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println("");
        }

    }}


