import java.util.Arrays;
public class StringArray {
    public static void main(String[] args) {
        String[] arr = new String[12];
        arr[0]="january";
        arr[1]="Feburary";
        arr[2]="March";
        arr[3]="Aprail";
        arr[4]="May";
        arr[5]="June";
        arr[6]="July";
        arr[7]="August";
        arr[8]="September";
        arr[9]="Octuber";
        arr[10]="Novenber";
        arr[11]="December";

        System.out.println(arr.length);

        System.out.println(Arrays.toString(arr));
        System.out.println();
        String[] array = {"Monday","Tuseday","Wednesday","Thursday","Friday","Saturday","Sunday"};
        System.out.println(Arrays.toString(array));
    }
}
