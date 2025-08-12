import java.util.Scanner;
public class array2D {
    public static void main(String[] args) {


        int[][] arr = ArrayUtility.input2Darray();
        Scanner sc = new Scanner(System.in);
        System.out.println("Your Array is :");
        ArrayUtility.Display2D(arr);
        System.out.println("Welcome to Array Searching\n");
        System.out.print("Enter the number you want to search: ");
        int num = sc.nextInt();
        boolean isFound = isFound(arr,num);
        if (isFound) {
            System.out.println("Your number was found in the array");
        } else {
            System.out.println("Your number was not found in the array");
        }

    }

    public static boolean isFound(int[][] arr, int num) {
        int i = 0;
        while(i<arr.length){
            int j = 0;
            while(j<arr[i].length){
                if (arr[i][j]==num) {
                    return true;
                }
                j++;
            }
            i++;
        }
        return false;
    }
    }
