import java.util.Scanner;

public class largestnumber {
    public static void main(String[] args) {
//        System.out.print("enter 3 numbers: ");
        Scanner input = new Scanner(System.in);
//        int a = input.nextInt();
//        int b = input.nextInt();
//        int c = input.nextInt();
//        int max = a;
//        if(b> max){
//            max = b;
//        }
//        if(c > max){
//            max = c;
//        }
//        System.out.println("the maximum number is: "+ max);
//        System.out.println(Math.max(45,67)); // this prints the highest among two numbers


        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();
        int max = Math.max(c,Math.max(a, b));
        System.out.print("the highest number is : "+ max);



    }
}
