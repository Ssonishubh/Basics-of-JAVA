import java.util.Scanner;
public class MinMaxArray {
    public static void main(String[] args) {
        int[] arr = ArrayUtility.InputArray();
        int Minimum = Minimum(arr);
        System.out.println("Minimum = "+Minimum);
        int Maximum = Maximum(arr);
        System.out.println("Maximum = "+Maximum);
    }

    public static int Minimum(int[] arr) {
        int min = Integer.MAX_VALUE ;
        int i = 0;
        while(i < arr.length){
            if(min>arr[i]){
                min = arr[i];
            }
            i++;
        }

        return min;
    }
    public static int Maximum(int[] arr) {
        if(arr.length==0) {

            return Integer.MAX_VALUE;
        }
        int max = arr[0];
        int i = 1;
        while(i< arr.length){
            if(max<arr[i]){
                max = arr[i];
            }
            i++;
        }


        return max;
    }


}
