import java.util.Scanner;
public class OccurenceOfNumber {
    public static void main(String[] args) {
        //how much time number is occour in an array
        int[] numarr = ArrayUtility.InputArray();
        System.out.println("Enter your number to search :");
        int input = input();
        int element = element(input,numarr);

        System.out.println("Your number Occoured (repeated) by "+element+" times");

    }

    public static int input() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        return num;

    }

    public static int element(int input,int[] numarr) {

        int index = 0;
        int occ = 0;
        while (index < numarr.length) {
            if (numarr[index] == input) {
                occ++;
            }
            index++;
        }
        return occ;
    }
}
