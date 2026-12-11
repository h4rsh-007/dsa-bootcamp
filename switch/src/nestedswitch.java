import java.util.Scanner;

public class nestedswitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empID = in.nextInt();
        String Department = in.next();

        switch(empID){
            case 1:
                System.out.println("Harsh");
                break;
            case 2:
                System.out.println("karunya");
            case 3:
                System.out.println("Chaityak");
                switch(Department){
                    case "IT":
                        System.out.println("It department");
                        break;
                    case "Cyber":
                        System.out.println("Cyber department");
                        break;
                    default:
                        System.out.println("enter valid department");
                }
                break;
            default:
                System.out.println("enter valid emp id");
        }

    }
}
