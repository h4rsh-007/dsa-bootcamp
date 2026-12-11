public class swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        swap(a,b);
//        System.out.println(a);
//        System.out.println(b);
        // doesnt change the value as it create a copy of value in method any changes in method will not reflect main fnc
    }
    static void swap(int num1 , int num2){
        int temp = num1;
        num1 = num2;
        num2 = temp;
    }
}