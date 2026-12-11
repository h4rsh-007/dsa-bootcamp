public class peakindexmountain852 {
    static void main(String[] args) {
        int [] arr = { 0,1,2,3,6,7,2};
        System.out.println(ans(arr));
    }
    static int ans(int[] arr){
        int low = 0;
        int high = arr.length -1;
        while(high > low){
            int mid = low + (high-low)/2;
            if(arr[mid] > arr[mid+1]){ //decreasing slope
                high = mid;
            }
            else if(arr[mid] < arr[mid+1]){ // increasing slope
                low = mid + 1;
            }

        }
        return high;
    }

}
