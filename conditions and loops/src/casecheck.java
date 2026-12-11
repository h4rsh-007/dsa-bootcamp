import java.util.Scanner;

public class casecheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ch = input.next().trim().charAt(0);

        //trim removes the extra spaces tht are at the begining
        //charAt( )fetches the character which are at the given index number
         if(ch >= 'a' && ch <= 'z'){
             System.out.println("lower case");
         }else{
             System.out.println("upper case");
         }


        

    }
}
