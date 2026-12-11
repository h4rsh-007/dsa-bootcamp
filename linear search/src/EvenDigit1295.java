public class EvenDigit1295 {

    public static void main(String[] args) {
        int[] arr = {1, 343, 32, 2424, 131, 341133};
        int ans1 = evendigit(arr);
        System.out.println(ans1);

    }

    static int evendigit(int[] arr){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int ans = evencount(num);
            if(ans % 2 == 0){
                count++;
            }



        }

       return count;
    }
    static int evencount(int num){
        int digit = 0;
        while( num > 0){
            digit++;
            num = num / 10;
        }
        return digit;
    }
}