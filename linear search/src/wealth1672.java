public class wealth1672 {
    static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,1}
        };
        int ans = maximumwealth(arr);
        System.out.println(ans);
    }
    static int maximumwealth(int[][] arr){
        int sum = 0;
        for (int row = 0; row < arr.length; row++) {
            int[] nums = arr[row];
            if(addrow(nums) > sum){
                sum = addrow(nums);
            }
        }
        return sum;


    }
    static int addrow (int[] nums){
        int sum = 0;
        for (int row = 0; row < nums.length; row++) {
            sum = sum + nums[row];
        }
        return sum;
    }


}
