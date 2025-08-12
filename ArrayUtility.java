import java.util.Scanner;

public class ArrayUtility {
    public static int[] InputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an ARRAY");
        int size = sc.nextInt();
        int[] arr = new int[size];
        int i = 0;
        while (i < size) {
            System.out.println("Enter Elements of Array " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
            i++;
        }
        return arr;
    }


    public static void display(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            System.out.print(arr[i] + " ");
            i++;
        }

        System.out.println();
    }

    public static int[][] input2Darray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Row size");
        int row = sc.nextInt();
        System.out.println("Enter Column Size");
        int column = sc.nextInt();

        int[][] arr2D = new int[row][column];
        int i = 0;
        while (i < row) {
            int j = 0;
            while (j < column) {
                System.out.println("Enter Element of ROW " + (i + 1) +
                        " , COLUMN " + (j + 1) + " : ");
                arr2D[i][j] = sc.nextInt();
                j++;
            }
            i++;
        }
        return arr2D;
    }

    public static void Display2D(int[][] arr) {
        int i = 0;
        while(i<arr.length){
            int j = 0;
            while(j<arr[i].length){
                System.out.print(arr[i][j]+" ");
                j++;
            }
            System.out.println();
            i++;
        }

    }
}

