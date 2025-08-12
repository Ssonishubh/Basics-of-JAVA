import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        System.out.println("Leap Year Calculator");
        Scanner sc= new Scanner(System.in);
        System.out.println("Eneer Year");
        int year = sc.nextInt();

        if (year % 400 == 0 || ( year % 4 == 0 && year % 100 != 0 ) ){
            System.out.println("This Year is a Leap Year");
        }
            else {
                System.out.println("This Year is Not leap year");
            }


        }
    }

