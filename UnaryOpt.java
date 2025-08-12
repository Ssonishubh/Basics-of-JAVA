import java.lang.*;
public class UnaryOpt {
    public static void main(String[] args) {
        int x = 5; // -
        int y = -x;
        int z = -y;
        System.out.println(z);

        int a = 5;

        System.out.println("post increment");
        a++;
        System.out.println(a);

        System.out.println("post decrement");
        a--;
        System.out.println(a);

        System.out.println("pre increment");
        ++a;
        System.out.println(a);

        int p = 2;
        System.out.println("pre increment");
        System.out.println(p++);
        System.out.println(p);

        int q = 2;
        System.out.println("post increment");
        System.out.println(++q);
        System.out.println(q);

    }
}
