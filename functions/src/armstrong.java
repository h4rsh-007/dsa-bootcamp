public class armstrong {
    public static void main(String[] args) {
        int a = 154;
        //boolean ans = isarmstrong(a);
        //System.out.println(ans);

        for(int i = 100; i < 1000; i++){
            if(isarmstrong(i)){
                System.out.println(i + " ");
            }
        }

    }

    static boolean isarmstrong(int num) {
        int original = num;
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            rem = rem * rem * rem;
            sum = sum + rem;
            num = num / 10;
        }
        if (sum == original) {
            return sum == original;
        }
        return false;
    }
        }







