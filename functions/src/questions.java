
//public class questions{
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//        isPrime(n);
//    }
//    static void isPrime(int num){
//        int c = 2;
//        if(num <= 1){
//            System.out.println("invalid input");
//            return;
//        }
//        while(num > c){
//            if(num % c == 0){
//                System.out.println("not prime");
//                return;
//            }else{
//                c++;
//            }
//        }
//        if(c >= num){
//            System.out.println("prime");
//        }
//
//    }
//






import java.util.Scanner;
public class questions{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean ans = isPrime(n);
        System.out.println(ans);
    }
    static boolean isPrime(int num){
        int c = 2;
        if (num <= 1){
            return false;
        }
        while(c*c <= num){
            if( num % c == 0){
                return false;
            }
            c++;


        }
        return c*c > num;
    }
}



