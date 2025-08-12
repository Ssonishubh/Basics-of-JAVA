import java.util.Arrays;
public class TwoDimentionalArray {
    public static void main(String[] args) {
        int[][] myarr = new int[2][3];
        myarr[0][0] = 5 ;
        myarr[0][1] = 8 ;
        myarr[0][2] = 4 ;
        myarr[1][0] = 1 ;
        myarr[1][1] = 9 ;
        myarr[1][2] = 7 ;

        System.out.println(Arrays.deepToString(myarr));

        System.out.println();


        int[][] arr = {{1,5,8},{2,5,6},{6,8,1}};

        int i = 0;
        while(i< arr.length){
            int j = 0;
            while(j< arr[i].length){
                System.out.print(arr[i][j] + " ");
                j++;
            }
            System.out.println();
            i++;
        }


    }
}
