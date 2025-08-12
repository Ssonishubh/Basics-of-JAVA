import java.util.Scanner;
public class SumAvg2Darr {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[][] arr = ArrayUtility.input2Darray();
        float Submisson = submisson(arr);
        System.out.println("Your Array Submisson is :");
        System.out.println(Submisson);
        System.out.println("Your Average is :");
        float Average = Average(arr,Submisson);
        System.out.println(Average);


    }

    public static float submisson(int[][] arr){
        int i=0;
        float sum =0;
        while(i<arr.length){
        int j=0;
        while(j<arr[i].length){
            sum = arr[i][j]+sum;
            j++;
        }
        i++;
    }

        return sum;
    }

    public static float Average(int[][]arr,float Submisson) {
        float avg = Submisson/(arr.length* arr.length);
        return avg;
    }

}
