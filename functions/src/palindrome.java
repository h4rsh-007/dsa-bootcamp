import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int a = in.nextInt();
        boolean ans = ispalindrome(a);
        System.out.println(ans);


    }
    static boolean ispalindrome(int num){
        int reversed = 0;
        int original = num;
        while(num > 0){
            int rem = num % 10;
            reversed = reversed * 10 + rem;
            num = num / 10;
        }
        return reversed == original;

    }

}
