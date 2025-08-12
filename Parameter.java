public class Parameter {
    public static void main(String[] args) {

        System.out.println(sum2Numbers(4,7));
        System.out.println(sum2Numbers(50,60));
        int num = sum2Numbers(2,4);
        System.out.println(num);
        System.out.println(sum2Numbers(-60,50));
        System.out.println(sum2Numbers(2,2));

    }

    public static int sum2Numbers( int a , int b ){

        System.out.println("First Number Recieved = " + a);
        System.out.println("Second Number Recieved = " + b);

        int Sum = a+b;
        return Sum;
    }
}
