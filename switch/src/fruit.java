import java.util.Scanner;

public class fruit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        String fruit = in.next();
//        switch (fruit) {
//            case "mango" -> System.out.println("King of fruits");
//            case "banana" -> System.out.println("yellow fruit");
//            case "guava" -> System.out.println("green fruit");
//            case "apple" -> System.out.println("sweet red fruit");
//            default -> System.out.println("enter valid fruit");
//        }
        int day = in.nextInt();
//        switch (day) {
//            case 1 -> System.out.println("monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("wednesday");
//            default -> System.out.println("enter valid number");
//        }
        switch(day){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("weekday");
                break;
            case 6:
            case 7:
                System.out.println("weekend");
                break;
            default:
                System.out.println("enter valid number");
        }
    }
}

