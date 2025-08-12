import java.util.Arrays;

public class MergeSoryArr {
    public static void main(String[] args) {
        int[] arr1 = ArrayUtility.InputArray();
        int[] arr2 = ArrayUtility.InputArray();;
        int[] merge = merge(arr1,arr2);
        ArrayUtility.display(merge);
    }

    public static int[] merge(int[] arr1,int[] arr2) {
        int i = 0, j = 0, k = 0;
        int newsize = (arr1.length + arr2.length);
        int[] arr3 = new int[newsize];

        while (i < arr1.length|| j<arr2.length) {
            if(j==arr2.length || (i<arr1.length && arr1[i]<arr2[j])){
                arr3[k] = arr1[i];
                i++;
                k++;
            }
            else{
                arr3[k] = arr2[j];
                j++;
                k++;
            }

        }
            return arr3;
        }


}
