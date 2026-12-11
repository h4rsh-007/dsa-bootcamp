public class scope {
   public static void main(String[] args) {
       int a = 10;
       String name = "harsh";

       {
           // block scope

          // int a = 12; already initialised outside the block in the same function, u cant reinitialised the same variable
           a = 100; // reassign the original ref variable to some other value, you can change the value of same ref variable
           name = "rohan";
           int c = 3; // value initialised in this block will remain in this block
           System.out.println(c);
           System.out.println(a);
           System.out.println(name);

       }
       int c = 12;
       System.out.println(c);
       System.out.println(a);
       System.out.println(name);

   }
}



//public class scope {
//    public static void main(String[] args) {
//        int a = 10;
//        String name = "harsh";
//
//        {
//            // block scope starts here — this { } is nested inside main's scope
//
//            // int a = 12; would NOT compile here.
//            // Reason: 'a' is already declared above, in the same enclosing method (main).
//            // This block is nested inside that scope, so declaring 'a' again
//            // collides with the existing one — Java throws "variable already defined".
//
//            a = 100;   // no 'int' here — this is reassignment, not declaration.
//            // Reaches out to the SAME 'a' from line above and changes its value.
//            // Legal because we're not creating a new variable, just mutating the existing one.
//
//            name = "rohan"; // same idea — reassigning the existing 'name', not redeclaring it
//
//            int c = 3; // 'c' is a brand new name, never declared before this point.
//            // No collision, so this declaration is completely valid.
//            // 'c' only exists inside this block — dies once '}' closes.
//
//            System.out.println(c); // 3
//            System.out.println(a); // 100 — reflects the reassignment above
//            System.out.println(name); // rohan — reflects the reassignment above
//        } // block ends — local 'c' from inside is destroyed here; 'a' and 'name' survive (they belong to main)
//
//        int c = 12; // valid — previous 'c' scope already ended, so no conflict.
//        // This is a totally new, separate 'c' living in main's own scope.
//        System.out.println(c); // 12
//    }
//}
