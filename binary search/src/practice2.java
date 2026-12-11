import java.util.Arrays;
import java.util.Scanner;

public class practice2{
    public  static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();

        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = in.nextInt();
        }
        int[] queries = new int[k];
        for (int i = 0; i < k; i++) {
            queries[i]  = in.nextInt();
        }



        String[] ans = searchqueries(arr1,queries);
        for (int i = 0; i < k; i++) {
            System.out.println(ans[i]);

        }



    }
    static String[] searchqueries(int[] arr, int[] queries){
        String[] result = new String[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int target = queries[i];
            int ans = binarysearch(arr,target);
            if(ans == 1){
                result[i] = "YES";
            }
            else{
                result[i] = "NO";
            }

        }
        return result;

    }
    static int binarysearch(int[] arr, int target){
        int low  = 0;
        int high = arr.length -1;
        while(high>=low){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return 1;
            }
            if(arr[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid -1;
            }
        }
        return -1;
    }
}


