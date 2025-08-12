import java.util.Scanner;

public class GradeCalcullator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Marks in Percentage");
        float marks = sc.nextFloat();

        if (marks >= 90) {
            System.out.println("A");
        } else if (marks >= 75) {
            System.out.println("B");
        } else if (marks >= 60) {
            System.out.println("C");
        } else if (marks >= 30) {
            System.out.println("D");
        } else {
            System.out.println("Fail");
        }
    }
}