public class spllitarray410 {
    static void main(String[] args) {
        int[] arr = {7, 2, 5, 10, 8};
        int k = 2;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        int high = sum;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        int low = max;
//        System.out.println(high);
//        System.out.println(low);

        int ans = binarysearch(arr, low, high, k);
        System.out.println(ans);

    }

    static int binarysearch(int[] arr, int low, int high, int k) {

        while (high > low) {
            int mid = low + (high - low) / 2;
            int sum1 = 0;
            int pieces = 0;
            for (int i = 0; i < arr.length; i++) {
                sum1 = sum1 + arr[i];
                if (sum1 > mid) {
                    i--;
                    pieces++;
                    sum1 = 0;
                }
            }
            pieces++;
            if (pieces <= k) {
                high = mid;
            } else {
                low = mid + 1;

            }

        }
        return low;
    }
}
