import java.util.Arrays;

public class VarArgs {
  public  static void main(String[] args) {
      /* varargs = variable length arguments
      it is used when u dont know how many arguments to pass
      */
    //fun(1,2,3,4,5,6,6);
    // now if u want mixed arguments you can do:
    mixed(1,2,"harsh","ronaldo","pessi");


    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void mixed(int a,int b, String ...c){
        System.out.println(a);
        System.out.println(b);
        System.out.println(Arrays.toString(c));
    }
}
