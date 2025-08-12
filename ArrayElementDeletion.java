import java.util.Arrays;
import java.util.Scanner;

import static java.nio.file.Files.delete;

public class ArrayElementDeletion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = ArrayUtility.InputArray();
        System.out.println("Write an element you have to delete = ");
        int del = sc.nextInt();
        int[] newarr = Delete(arr,del);
        System.out.println("Here is your array");
        ArrayUtility.display(newarr);
    }

    public static int[] Delete(int[] arr,int del){
   int occ = OccurenceOfNumber.element(del,arr);
    if(occ==0){
        return arr;
    }
    int newsize = arr.length - occ;
    int[] newarr = new int[newsize];

    int i=0;
    int j=0;
    while(i<arr.length){
       if(arr[i] != del){
           newarr[j] = arr[i];
           j++;
       }
           i++;
    }

        return newarr;
    }


}
