import java.util.Scanner;

public class CompoundIntrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of p,R and t to find Compound Intrest");
        System.out.println("P");
        float p = sc.nextFloat();
        System.out.println("t");
        float t = sc.nextFloat();
        System.out.println("R");
        float r = sc.nextFloat();

        System.out.println("Compound Intrest is ");
        double CI =  p  *   Math.pow ((1+r/100) , t) ;
        System.out.println(CI);
    }
}

