public class ceiling {
    static void main(String[] args) {
        int[] arr = {2,3,5,9,14,16,18};
        int target = 20;
        // ceiling = smallest element in array >= target
        int ans = findceiling(arr,target);
        System.out.println(ans);
    }
    static int findceiling(int[] arr, int target){
        int low = 0;
        int high = arr.length -1;
        int mid;
        while(high >= low){
            mid = low + (high-low)/2;
            if(arr[mid] == target){
                return arr[mid];
            }
            if(arr[mid] < target){
                low = mid+1;
            }
            if(arr[mid] > target){
                high = mid -1;
            }

        }
        if(low < arr.length){
            return arr[low];
        }

return -1;
    }
}
