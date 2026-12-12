public class binarysearchoninfinitearray {
    static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int target = 100;
        System.out.println(search(arr,target));
    }
    static int search(int[] arr, int target){
        int low = 0;
        int high = 1;

       while(target > arr[high]){
           low = high + 1;
           high = 2*low + 1;

       }
       return binarysearch(arr,target,low,high);
    }
    static int binarysearch(int[] arr,int target, int low, int high){
        while(high >= low){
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
        return -1;
    }
}

