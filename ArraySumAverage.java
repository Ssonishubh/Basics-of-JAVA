import java.util.Scanner;
public class ArraySumAverage {
    public static void main(String[] args) {
        //code in utility array
        int[] numarr = ArrayUtility.InputArray();
                         //class name[]Method name
        long sum = sum (numarr);
        double Avearage = Average (numarr);

        System.out.println("Your Array Sum is : "+sum);
        System.out.println("Your Array Average is : " + Avearage );
        }

    public static long sum(int[] numarr) {
        int i = 0;
        int add = 0;
        while(i< numarr.length){
          add += numarr[i];
            i++;
        }
        return add;
    }

    public static double Average(int[] numarr) {
        double sum = sum (numarr);

        return  (sum/numarr.length);
    }

    }

