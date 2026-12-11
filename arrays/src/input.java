import java.util.Arrays;
import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner in = new Scanner(System.in);


        // array of primitives


//        for(int i = 0; i < arr.length; i++){
//            arr[i] = in.nextInt();
//        }
        // input using loops
//        for (int num : arr) { // for every element in array,print the element
//            System.out.print(num + " "); // this is enhanced form, num represents elements of array
//        }

        // otherwise

//        for(int i = 0; i < arr.length;i++){
//            arr[i] = in.nextInt();
//        }
//        for(int i = 0; i<arr.length;i++){
////            System.out.print(arr[i] + " ");
//            // or
//        }
//        System.out.println(Arrays.toString(arr));
//
// array of objects
        String[] str = new String[4];
        for(int i = 0 ; i < str.length; i++){
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));
    }
}


