import java.util.Arrays;

public class selectionsort {
    static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        selectionsort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void selectionsort(int[] arr){
        for (int i = 0; i < arr.length-1; i++) {
            int lastposi = arr.length-1-i;
            int maxindex = 0;
            for (int j = 1; j <= lastposi ; j++) {
                if(arr[j] > arr[maxindex]){
                    maxindex = j;
                }

            }
            int temp = arr[maxindex];
             arr[maxindex] = arr[lastposi];
             arr[lastposi] = temp;


        }
    }
}
