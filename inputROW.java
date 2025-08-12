import java.util.Scanner;
public class inputROW {
    public static void main(String[] args) {
        System.out.println("Eter no of ROWS");
        Scanner sc = new Scanner(System.in);
        int NoOfRows = sc.nextInt();
        FirstPattern(NoOfRows);
        System.out.println("------------------------------------------1-------------------------------------------");
        SecondPattern(NoOfRows);
        System.out.println("------------------------------------------2-------------------------------------------");
        ThirdPattern(NoOfRows);
        System.out.println("------------------------------------------3-------------------------------------------");
        FourthPattern(NoOfRows);
        System.out.println("------------------------------------------3-------------------------------------------");

    }

        public static void FirstPattern(int maxrow) {
            int rows = 0;
            while (rows < maxrow) {
                System.out.print("*");
                int i = 0;
                while (i < rows) {
                    System.out.print(" *");
                    i++;
                }
                System.out.println();
                rows++;
            }
        }
    public static void SecondPattern(int mexrow) {
        int rows = mexrow ;
        while (rows > 0) {
            int i = 0;
            while (i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }

    public static void ThirdPattern(int mxrow) {
        int rows = mxrow ;
        while (rows > 0) {
            //this loop print spaces
        int j=0;
        while(j<rows){
            System.out.print("  ");
            j++;
        }
        //this loop print stars

            int i = 0;
            while(i<=(mxrow-rows)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }


    public static void FourthPattern(int mxrow) {
        int rows = mxrow ;
        while (rows > 0) {
            //this loop print spaces
            int j=0;
            while(j<rows){
                System.out.print(" ");
                j++;
            }
            //this loop print stars

            int i = 0;
            while(i<=(mxrow-rows)) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
}
