public class Arrays {
    public static void main(String[] args) {
        //first declaration syntax
        int[] myarr = new int[5];
        myarr[0] = 10;
        myarr[1] = 20;
        myarr[2] = 30;
        myarr[3] = 40;
        myarr[4] = 50;

        int indexx = 2;

        System.out.println(myarr[0]);
        System.out.println(myarr[1]);
        System.out.println(myarr[indexx]);
        System.out.println(myarr[3]);
        System.out.println(myarr[4]);

        System.out.println();
        System.out.println();
        System.out.println();
        //Second declaration syntax
        int[] arr = {10,20,30,40,50,60,70,80,90,100};


        //System.out.println(myarr[0]);
        //System.out.println(myarr[1]);
        //System.out.println(myarr[2]);
        //System.out.println(myarr[3]);
       // System.out.println(myarr[4]);;

        //Array Traversal
        int index = 0;
        while(index<arr.length){ //L=10
            System.out.println(arr[index]);
            index++;
        }


    }
}
