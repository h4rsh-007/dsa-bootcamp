import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {
     public static void main(String[] args) {
         /*
         1 2 3
         4 5 6
         7 8 9
          */
        Scanner in = new Scanner(System.in);
         int[][] arr = new int[3][3];

          // or

//         int[][] arr = {
//                 {1,2,3},
//                 {4,5,6},
//                 {7,8,9}
//         };

         for (int row = 0; row < arr.length; row++) {
             for (int col = 0; col < arr[row].length; col++) {
                 // arr[row].length = every array at that row the length of that array
                 arr[row][col] = in.nextInt();
             }
         }
         for (int row = 0; row < arr.length; row++) {
             for (int col = 0; col < arr[row].length; col++) {
                 System.out.print(arr[row][col] + " ");
             }
             System.out.println();

         }

     }
}
// arr.length = gives no of rows
