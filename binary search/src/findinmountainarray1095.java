public class findinmountainarray1095 {
    static void main(String[] args) {
        int[] arr = {1,3,5,4,2};
        int target = 2;
        int ans = peak(arr);
//        System.out.println(ans);
        int mainans = binarysearch(arr,target,ans);
        System.out.println(mainans);

    }
    static int peak(int[] arr){
        int low = 0;
        int high = arr.length - 1;
        while(high > low){
            int mid = low + (high-low)/2;
            if(arr[mid] > arr[mid+1]){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }

    static int binarysearch(int[] arr, int target, int peak){
        int low = 0;
        int high = peak;
        while( high >= low){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] > target){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }

        }
        int start = peak+1;
        int end = arr.length - 1;
        while(end >= start){
            int mid = start + (end-start)/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] > target){
                end = mid - 1;;
            }
            else {
               start = mid + 1;
            }

        }
        return -1;
    }
}
