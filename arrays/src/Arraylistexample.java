import java.util.ArrayList;
import java.util.Scanner;

public class Arraylistexample {
  public  static void main(String[] args) {

      // Syntax
      ArrayList<Integer> list = new ArrayList<>();
//      list.add(47);
//      list.add(437);
//      list.add(472);
//      list.add(467);
//      list.add(479);
//
//      System.out.println(list);
//      list.set(0, 67);
//      System.out.println(list);
//      list.remove(2);
//      System.out.println(list);

Scanner in = new Scanner(System.in);

// get item at any index
      for (int i = 0; i < 5; i++) {
          list.add(in.nextInt());
      }
      System.out.println(list);

      for (int i = 0; i < 5; i++) {
          System.out.println(list.get(i));

      }
//      for (int i = 0; i < 5; i++) {
//          list.add(in.nextInt());
//      }
//      System.out.println(list);

    }
}
