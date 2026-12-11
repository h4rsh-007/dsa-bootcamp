import java.util.Arrays;

public class practice {
    static void main(String[] args) {
      int[] arr = { 5, 1, 2, 3, 4};
      int ans = search(arr);
        System.out.println(ans);
    }
    static int search(int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        while (high >= low) {
            int mid = low + (high - low) / 2;
            if (mid > 0 && arr[mid] < arr[mid - 1]) {
                return mid;
            }
            if (arr[low] <= arr[mid] && arr[mid] > arr[high]) { // sorted
                low = mid + 1;
            }
            else if (arr[mid] < arr[low]) {
                high = mid -1;
            }
            else{
                return low;
            }
        }
        return -1;

    }
}