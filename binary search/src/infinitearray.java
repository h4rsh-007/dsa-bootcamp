//https://www.geeksforgeeks.org/dsa/find-position-element-sorted-array-infinite-numbers/
// amazon interview question
public class infinitearray {
    static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,143,2423,5252,6333,7233,8314,9124};
        int target = 5;
        System.out.println(ans(arr,target));
    }
    static int ans(int[] arr, int target){
        int start = 0;
        int end = 1;
        while(target > arr[end]){
            int newstart = end + 1;
            end = end + (end-start+1)*2;
            start = newstart;
        }
        return binarysearch(arr,target,start,end);

    }
    static int binarysearch(int[] arr, int target, int start, int end){
        while(end >= start){
            int mid = start + (end-start)/2;
            if(arr[mid] < target){
                start = mid+1;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else{
                return mid;
            }
        }

        return -1;

    }
}
