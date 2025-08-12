import java.util.Arrays;
public class ArrPalndrom {
    public static void main(String[] args) {
        int[] arr = ArrayUtility.InputArray();
        boolean isPalendrome = isPalendrome(arr);
        if (isPalendrome) {
            System.out.println("Your ARRAY is Palendrome");
        } else {
            System.out.println("Your ARRAY is not Palendrome");
        }
    }
public static boolean isPalendrome(int[] arr) {
    int i = 0;
    while(i<arr.length/2){
        if (arr[i] != arr[arr.length - 1-i]){
            return false;
        }
        i++;
    }

    return true;
}
}