import java.util.Arrays;

public class Overloading {
    public static void main(String[] args) {
        fun("harsh");
        //int ans = sum(1,2,7);
        //System.out.println(ans);
        demo(1,2,3,4,5,6,7);
        demo("harsh","ronaldo","pessiboy","gayboy");
    }
    static void fun(int a){
        System.out.println(a);

    }
    static void fun(String name){
        System.out.println(name);
    }
    static int sum(int a , int b){
        return a+b;
    }
    static int sum(int a , int b, int c){
        return a+b+c;
    }
    static void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void demo(String ...v){
        System.out.println(Arrays.toString(v));
    }
}
