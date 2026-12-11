public class practice {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int target = 6;
        int ans = searchinrange(arr,1,3,6);
        System.out.println(ans);



    }
    static int searchinrange(int[] arr,int start ,int end, int target){
        if(arr.length == 0){
            return -1;
        }
        for(int i = start; i < end ; i++){
            if(arr[i] == target){
                return arr[i];
            }


        }
        return -1;

    }

}
