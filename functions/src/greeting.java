import java.util.Scanner;

public class greeting {
    public static void main(String[] args) {
    //String message = greeting();
      //  System.out.println(message);
        Scanner in = new Scanner(System.in);
        //System.out.print("Enter your name: ");
       // String name = in.next();
      //  String ans = greeting1(name);
       // System.out.println(ans);
        greeting("harsh");
    }

    // for return types if u have specfied something as a return types you have to return it
    static String greeting1(String name){
        String message = "hello "  +name;
        return message;
    }


    static void greeting(String name){
        System.out.println("hello how are you " +name);
    }
}
