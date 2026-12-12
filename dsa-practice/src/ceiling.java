public class ceiling {
    static void main(String[] args) {
        int[] arr = {2,3,5,9,14,16,18};
        int target = 1;
        // ceiling = smallest element in array greater  or = target
        System.out.println(binarysearch(arr,target));

    }
    static int binarysearch(int[] arr, int target){
        int low = 0;
        int high = arr.length -1;
        while(high >= low){
            int mid = low + (high-low)/2;
            if(arr[mid] == target){
                return arr[mid];
            }
            else if(arr[mid] > target){
                high = mid-1;
            }
            else{
                low = mid + 1;
            }


        }
        return arr[low];
    }
}
