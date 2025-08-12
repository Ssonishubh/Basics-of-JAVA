import java.util.Scanner;

public class BitwiseOpt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bitwise Oprators\n\n");
        System.out.println("input");
        System.out.println("A");
        int n1 = sc.nextInt();
        System.out.println("B");
        int n2 = sc.nextInt();

        System.out.println("Output\n\n");

        int or = n1 | n2;
        System.out.println("OR = " + or);

        int and = n1 & n2;
        System.out.println("AND = " + and);

        int xor = n1 ^ n2;
        System.out.println("XOR = " + xor);

        int not = ~n1;
        System.out.println("NOT = " + not);

        int LS = n1 << 3 ;  //(3 is how much digit yo want to shift)
        System.out.println("Left Shift = " + LS);

        int RS = n1 >> 1 ;  //(3 is how much digit yo want to shift)
        System.out.println("Right Shift = " + RS);
    }
}



