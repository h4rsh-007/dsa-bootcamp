public class searchinrange {
    public static void main(String[] args) {
        int[] arr = {1,-4,5,6,-7,2};
        int target = -4;
        int ans = search(arr,0,2,-4);
        System.out.println(ans);

    }
    static int search(int[] arr,int start,int end,int target){
        if(arr.length == 0){
            return -1;
        }
        for (int i = start; i < end ; i++) {
            if(arr[i] == target){
                return i;
            }

        }
        return -1;
    }
}
