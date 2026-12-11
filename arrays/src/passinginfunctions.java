import java.util.Arrays;

public class passinginfunctions {
   public static void main(String[] args) {
       int[] nums = { 3,5,6,7,8};
       System.out.println(Arrays.toString(nums));
        change(nums);
       System.out.println(Arrays.toString(nums));
    }
    static void change(int[] arr){
       arr[0] = 47;
    }
}
/* mutable behavior - u can change the objects */

// nums- ref varible, pointng to an object in heap which is 3,5,6,7,8
// then the copy of ref variable is passed in the fnc which is arr and its pointing to the same object in heap
// so arr[0] = 47 will change the original ref variable , both pointing to same obj