import java.util.Arrays;

public class bubblesort {
    static void main(String[] args) {
        int[] arr = {5,3,2,4,1};
        bubblesort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubblesort(int[] arr){
        boolean swapped;
        for (int i = 0; i < arr.length-1; i++) {
            swapped = false;
            for (int j = 1; j < arr.length - i ; j++) {
                if(arr[j] < arr[j-1]){
                   int temp = arr[j];
                   arr[j] = arr[j-1];
                   arr[j-1] = temp;
                    swapped = true;
                }

            }
            if(!swapped){
                break;
            }
        }



    }

}
