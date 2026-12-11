public class minimuminrotatedsortedarray153 {
    static void main(String[] args) {
        int[] arr = {4,5,6,1,2,3};
        int ans = minimum(arr);
        System.out.println(ans);
    }
    static int minimum(int[] arr){
        int low = 0;
        int high = arr.length -1;
        while(high > low){
            int mid = low + (high-low)/2;
            if(arr[mid] > arr[high]){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return arr[low];

    }
}
