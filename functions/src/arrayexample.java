import java.util.Arrays;

public class arrayexample {
   public static void main(String[] args) {
       int[] arr = {1,2,3,45,3};
       int[] ary = {2, 3, 4};
       changearray(ary);
       changearray2(arr);
       System.out.println(Arrays.toString(arr));
       System.out.println(Arrays.toString(ary));

    }
    static void changearray(int[] nums){
       nums[0] = 47;
       // if you make change to the object via this ref variable same object will be changed
    }
    static void changearray2(int[] nums){
       nums[0] = 67;
    }
}

/*

Yes. In Java, arrays are objects — `arr` and `ary` are reference variables, not the array data itself. They hold a reference (address) to the array object on the heap.

That's exactly why `changearray(ary)` and `changearray2(arr)` work — you pass the reference into the method, `nums` inside the method points to the *same* array object, so `nums[0] = 47` mutates the actual array. When you print `arr` and `ary` back in main, they'll show the changed values (47 and 67 respectively), because there's only one array object each — just multiple variables/references pointing to it.

This is different from primitives (`int`, `double`, etc.), which are passed by value — a copy is made, and changes inside a method don't reflect back.
 */
