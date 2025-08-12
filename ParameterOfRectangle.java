import java.util.Scanner;

public class ParameterOfRectangle {
    public static void main(String[] args) {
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
}
