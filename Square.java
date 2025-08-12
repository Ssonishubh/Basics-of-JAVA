import java.util.Scanner;
public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number to find square");
        int square = sc.nextInt();

        System.out.println("Your First Answer is");
        System.out.println(square*square);

        System.out.println("Enter your number 2 to find square");
        float sq = sc.nextFloat();
        System.out.println("Your Second Answer is");
        double s = Math.pow((sq),2);
        System.out.println(s);

    }
}
