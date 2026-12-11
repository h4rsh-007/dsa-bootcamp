import java.util.Arrays;

public class TwoSumII167 {
    static void main(String[] args) {
        int[] arr = {2,7,11,15};
        int target = 26;
        int[] ans = twoSum(arr,target);
        System.out.println(Arrays.toString(ans));

    }
    static int[] twoSum(int[] arr, int target) {
        int need;
        for(int i = 0; i  < arr.length; i++){
            need = target - arr[i];
            int ans = binarysearch(arr,need,i+1);

            if(ans != -1){
                return new int[]{i+1,ans+1};
            }
        }
        return new int[]{-1,-1};

    }
    static int binarysearch(int[] arr, int need,int low){
        int high = arr.length -1;
        while(high >= low){
            int mid = low + (high-low)/2;
            if(arr[mid] == need){
                return mid;
            }
            if(arr[mid] > need){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return -1;
    }
}
