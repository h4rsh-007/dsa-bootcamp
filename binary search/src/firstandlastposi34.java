import java.util.Arrays;

public class firstandlastposi34 {
    static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 3, 3, 4, 6};
        int target = 3;
        int[] ans = searchrange(arr, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] searchrange(int[] arr, int target) {
        int[] ans = {-1, -1};
        int start = search(arr, target, true);
        int end = search(arr, target, false);
        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    static int search(int[] arr, int target, boolean findindex) {
        int low = 0;
        int high = arr.length - 1;
        int ans = -1;
        while (high >= low) {
            int mid = low + (high - low) / 2;
            if (arr[mid] > target) {
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                 ans = mid;
                if (findindex) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            }



        }
        return ans;

    }
}
