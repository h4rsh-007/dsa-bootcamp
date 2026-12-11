import java.util.Arrays;
import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
          /*
          1 2 3
          4 5 6
          7 8 9
           */
//        int[][] arr2 = new int[3][2];
//         int[][] arr2  = {
//                 {1,2,3},
//                 {4,5,6},
//                 {7,8,9},
//         };
//         System.out.println(Arrays.toString(arr2));


        int[][] arr = new int[3][3];

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                arr[row][col] = in.nextInt();
            }
        }
//        for (int row = 0; row < 3; row++) {
//            for (int col = 0; col < 3; col++) {
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println();
//        }

        // or a better version
//        for (int row = 0; row < 3; row++) {
//            System.out.println(Arrays.toString(arr[row]));
//        }
        for(int[] a : arr){
            System.out.println(Arrays.toString(a));
        }
    }
}

