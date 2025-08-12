import java.util.Arrays;
public class ReverseArray {
    public static void main(String[] args) {
        System.out.println("Enter your array to reverse");
       int[] arr = ArrayUtility.InputArray();

        System.out.println("Here is your reverse of array");
        int[] Reverse = Reverse(arr);
        ArrayUtility.display(Reverse);
        }


        public static int[] Reverse(int[] arr){
            int i = Integer.MAX_VALUE;
            int j = Integer.MIN_VALUE;
            int newsize = arr.length;
           int[] newarr = new int[newsize];

           while(i<arr.length){
              while(j<arr.length){
                  arr[i] = newarr[j];
                  j++;
              }
              i++;
           }
           return newarr;
    }
}
