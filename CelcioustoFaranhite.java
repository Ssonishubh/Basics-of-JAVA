import java.util.Scanner;

public class CelcioustoFaranhite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of Celcious to covert in Faranhite");
        System.out.println("Faranhite");
        float F = sc.nextFloat();

        double C = (F-32) * 5/9 ;

        System.out.println( C +" celcious");

    }
}

