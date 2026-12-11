public class searchinrotatedarrayduplicates {
    public static void main(String[] args) {
        int[] arr = {2,3,5};
        int pivot = pivot(arr);
//        System.out.println(pivot);

        System.out.println(pivot);
    }



    static int pivot(int[] arr){
        int low = 0;
        int high = arr.length-1;
        while(high >= low){
            int mid = low + (high-low)/2;
            if(mid < high && arr[mid] > arr[mid+1]){
                return mid;
            }
            if(mid > low && arr[mid] < arr[mid-1]){
                return mid-1;
            }
            if(arr[low] == arr[mid] && arr[mid] == arr[high]){
                if(arr[low] > arr[low+1]){
                    return low;
                }
                low++;

                if(arr[high-1] > arr[high]){
                    return high-1;
                }
                high--;
            }
            else if(arr[low] < arr[mid] || arr[mid] == arr[low] && arr[mid] > arr[high]){
                low = mid + 1;
            }
            else{
                high = mid -1;
            }
        }
        return arr[arr.length-1];
    }


}
