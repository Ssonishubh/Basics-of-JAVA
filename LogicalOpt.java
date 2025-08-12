import java.util.Scanner;
public class LogicalOpt {
    public static void main(String[] args) {
        System.out.println("Welcome to Ticket discount Calculator");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Anuall Salary : ");
        int Salary = sc.nextInt();
        System.out.println("Are you a Female (True/False )");
        boolean IsFemale = sc.nextBoolean();


        if (Salary<100000){
            System.out.println("You got Free Ticket");
        }
        else if(IsFemale){
            System.out.println("Your Ticket Disscount is 75%");
        }
        else if (Salary < 800000 && !IsFemale){
            System.out.println("Your Ticket Disscount is 25%");
        }
        else{
            System.out.println("You dont Get Disscount");
        }


    }
}
