import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        // syntax
        // datatype[] variable name = new datatype[size];
        // store 5 roll no:
        //int[] rnos = new int[5];
        // or directly
        int[] rnos2 = {1, 34, 43, 24, 14};
        int[] ros; // delcaration of array ros is getting defined in the stack
        ros = new int[5]; // initialisation ,actually here object is being created in the heap memory
        System.out.println(ros[0]);
        String[] arr = new String[5];
        System.out.println(arr[0]);


    }
}