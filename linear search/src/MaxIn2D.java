import java.util.Arrays;

public class MaxIn2D {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 67,99},
                {6, 7, 8, 9},
        };
        int[] result = max(arr);
        System.out.println(Arrays.toString(result));


    }

    static int[] max(int[][] arr) {
        int max = arr[0][0];
        int maxrow = 0;
        int maxcol = 0;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (max < arr[row][col]) {
                    max = arr[row][col];
                    maxrow = row;
                    maxcol = col;
                }

            }

        }
        return new int[]{maxrow,maxcol};
    }
}



