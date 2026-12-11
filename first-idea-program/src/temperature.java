import java.util.Scanner;
public class temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter temp in deg: ");
        float tempD = input.nextFloat();
        float tempF = (tempD * 9/5)+32;
        System.out.println("temp in f: " + tempF);

    }

}
