import java.util.Scanner;

public class VarrArgs {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter 2 numbers: ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int ans = sum(num1,num2);
        System.out.println("sum = " +ans);
        //multiply();

    }
    static int sum(int a, int b){
        return a+b;
    }
    static void multiply(){
        Scanner in = new Scanner(System.in);
        System.out.print("enter 2 numbers: ");
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int ans = num1 * num2;
        System.out.println(ans);
    }
}
