import java.util.Arrays;

public class searchinstrings {
    public static void main(String[] args) {
        String name = "Harsh";
        char target = 's';
//        System.out.println(search2(name,target));

        // gonna print name in array format
        System.out.println(Arrays.toString(name.toCharArray()));
    }
    static boolean search2(String name,char target){
        if(name.length() == 0){
            return false;
        }
       for(char ch: name.toCharArray()){
           if (ch == target) {
               return true;
           }
            }
       return false;

        }

    }

//
//    static boolean search(String name,char target){
//        if(name.length() == 0){
//            return false;
//        }
//        for (int i = 0; i < name.length(); i++) {
//            if(target == name.charAt(i)){
//                return true;
//            }
//
//        }
//        return false;
//    }
//}
