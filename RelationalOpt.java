import java.util.Scanner;
public class RelationalOpt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cheak your age");
        int age = sc.nextInt();

        if (age <= 18){
            System.out.println("Teen");
        }
        else{
            if (age >= 60){
                System.out.println("Old");
            }
            else{
                System.out.println("Young");
            }
        }

    }
}
