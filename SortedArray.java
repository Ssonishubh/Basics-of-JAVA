import java.util.Scanner;
public class SortedArray {
    public static void main(String[] args) {
        int[] arr = ArrayUtility.InputArray();
        Boolean  Decreasing =  Decreasing(arr);
        Boolean increasing = increasing(arr);

        if(increasing || Decreasing){
            System.out.println("Your array is SORTED");
        }
        else{
            System.out.println("Your array is UNSORTED");
        }

    }

    public static Boolean Decreasing(int[] arr) {
        int i = 1;
        while(i<arr.length) {
            if (arr[i] > arr[i-1]) {
             return false;
            }
                i++;
        }
       return true;
    }
    public static Boolean increasing(int[] arr) {
        int i = 1;
        while(i<arr.length) {
            if (arr[i] < arr[i-1]) {
                return false;
            }
            i++;
        }
        return true;

    }


}
