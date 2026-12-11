public class Main{
    public static void main(String[] args) {
    int[] nums = {23,45,24,52,-3,51};
    int target = 52;
    int ans = linearsearch(nums,target);
        System.out.println(ans);

    }
    // search in the array : return the index if item found
    // otherwise if item not found return -1
    static int linearsearch(int[] arr,int target){
        if(arr.length == 0){
            return -1;
        }
        // run a for loop
        for (int index = 0; index < arr.length; index++) {
            if(arr[index] == target){
                return index;
            }

        }
        // this line will execute if none of the return statements above have executed
        return -1;
    }
}