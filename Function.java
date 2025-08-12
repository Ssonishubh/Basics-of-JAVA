import java.util.Scanner;

public class Function {
    public static void main(String[] args) {

        Shubham();

        Triangle();

        ParameterOfRectangle();

        OddEven();

        Shubh();

    }





    public static void Shubham(){
        System.out.println("Goodmorning Shubham");
    }









    public static void Triangle() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values base and height");
        System.out.println("Height");
        float f1 = sc.nextFloat();
        System.out.println("Base");
        float f2 = sc.nextFloat();

        System.out.println("Area of Triangle is ");
        float f3 =  (f1*f2)/2;
        System.out.println(f3+" cm");
    }









    public static void ParameterOfRectangle(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of Length of four sides of rectangle");
        System.out.println("L1");
        float f1 = sc.nextFloat();
        System.out.println("L2");
        float f2 = sc.nextFloat();
        System.out.println("L3");
        float f3 = sc.nextFloat();
        System.out.println("L4");
        float f4 = sc.nextFloat();

        float sum = f1+f2+f3+f4;
        System.out.println("Parameter of Rectagle is ");
        System.out.println(sum+" cm");
    }










    public static void OddEven() {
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





    public static void Shubh(){
        System.out.println("Thankyou");
    }

}
