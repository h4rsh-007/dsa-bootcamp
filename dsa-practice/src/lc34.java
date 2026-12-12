import java.util.Arrays;

public class lc34 {
    static void main(String[] args) {
        int[] arr = {5,7,7,8,8,10};
        int target = 3;
        System.out.println(Arrays.toString(search(arr,target)));

    }
    static int[] search(int[] arr,int target){
        int[] ans = {-1,-1};
        ans[0] = binarysearch(arr,target,true);  // first posi
        ans[1] = binarysearch(arr,target,false); // last posi

        return ans;


    }


    static int binarysearch(int[] arr , int target,boolean findindex){
        int low = 0;
        int high = arr.length -1;
        int ans = -1;
        while(high>=low){
            int mid = low + (high-low)/2;
            if(arr[mid] < target){
                low = mid + 1;
            }
            else if(arr[mid] > target){
                high = mid - 1;
            }
            else{
                ans = mid;
                if(findindex){
                    high = mid-1;
                }
                else{
                    low = mid+1;
                }
            }
        }
        return ans;
    }

}
