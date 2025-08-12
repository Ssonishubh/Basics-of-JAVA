import java.util.Scanner;
public class SumDigonal2Darr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = ArrayUtility.input2Darray();
        ArrayUtility.Display2D(arr);
        System.out.println("Your Array Digonals Submisson is :");
        float leftSubmisson = leftsubmisson(arr);
        float rightSubmisson = rightsubmisson(arr);
        float sum = leftSubmisson+rightSubmisson;
        if (arr.length%2 != 0){
            int index =arr.length/2;
            sum -= arr[index][index] ;
        }
        System.out.println(sum);

    }

    public static float leftsubmisson(int[][] arr) {
        int i = 0;
        float sum = 0;
        while (i < arr.length) {
                    sum = arr[i][i] + sum;
                    i++;
        }

        return sum;
    }
    public static float rightsubmisson(int[][] arr) {
        int i = 0;
        float sum = 0;
        while (i < arr.length) {
            int col = arr.length - 1 - i;
            sum += arr[i][col];
            i++;
        }

        return sum;
    }
}