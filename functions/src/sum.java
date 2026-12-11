import java.util.Scanner;

public class sum {
    public static void main(String[] args) {
//       sum();
      // int ans = multiplication();
        //System.out.println(ans);

        int ans2 = sum2(50,60);
        System.out.println(ans2);
    }
//    static void sum(){
//        Scanner in = new Scanner(System.in);
//        System.out.print("enter 2 numbers: ");
//        int num1 = in.nextInt();
//        int num2 = in.nextInt();
//        int sum = num1 + num2;
//        System.out.println("sum is: " +sum);
//    }

// in () we can pass arguments,pass the value of numbers when you are calling method in main
     static int sum2(int a,int b){
        int sum = a+b;
        return sum;
     }





    static int multiplication(){
        Scanner in = new Scanner(System.in);
        System.out.print("enter 2 numbers: ");
        int num3 = in.nextInt();
        int num4 = in.nextInt();
        int product = num3 * num4;
        return product;

    }
}