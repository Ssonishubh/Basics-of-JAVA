import java.util.Scanner;

public class AreaOfTriangle{
    public static void main(String[] args) {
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
}

