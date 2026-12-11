public class searchinrotatedarray33 {
    static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 0, 1, 2};
        int target = 7;
        int ans = search(arr,target);
        System.out.println(ans);
    }
    static int search(int[] arr , int target){
        int pivot = pivot(arr);
        if(pivot == -1){ // array is not rotated
            return binarysearch(arr,target,0,arr.length-1);
        }
        if(arr[pivot] == target){
            return pivot;
        }
        if(arr[0] >= target){
            return binarysearch(arr,target,pivot+1,arr.length-1);
        }
        if(arr[0] < target){
            return binarysearch(arr,target,0,pivot -1);
        }
        return -1;
    }
 // this will not work for duplicate values
    static int pivot(int[] arr) {

        int low = 0;
        int high = arr.length - 1;
        while (high >= low) {
            int mid = low + (high - low) / 2;
            if (mid < high && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            else if(mid > low  && arr[mid] < arr[mid-1]){
                return mid-1;
            }
            else if (arr[low] >= arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }


        }
        return -1;

    }


    static int binarysearch(int[] arr, int target, int low , int high){

        while(high >= low){
            int mid = low + (high-low)/2;
            mid = low + (high-low)/2;
            if(arr[mid] == target){
                return mid;
            }
            if( arr[mid] < target){
                low = mid+1;
            }
            if( arr[mid] > target){
                high = mid -1;
            }
        }
        return -1;
    }


}

