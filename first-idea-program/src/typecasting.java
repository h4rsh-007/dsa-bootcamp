import java.util.Scanner;

public class typecasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        float num = input.nextFloat();
//        System.out.println(num);

        // type casting- compressing a bigger number in a smaller type explicitly
//        int num = (int)(47.56f);
//        System.out.println(num);

        // automatic type promotion in expressions
//        int a = 258;
//        byte b = (byte)(a); //258 % 256 = 2
//        System.out.println(b);
//
//        byte a = 50;
//        byte b = 50;
//        byte c = 100;
//        int d = (a*b)/c;
//        System.out.println(d);
//

//        int num = 'A';
//        System.out.println(num);

        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 52.67f;
        double d = 0.1253;
        double result = (f*b)+(i/c)-(d*s);
        // float+int-double
        System.out.println((f*b) + " " + (i/c)+ " " + (d*s));
        System.out.println(result);
    }
}
