public class shadowing {

    // Class variable (static) — belongs to the class itself, not any object.
    // Exists in memory as soon as the class loads. Value: 10.
    static int a = 10;

    public static void main(String[] args) {

        // Local variable 'a' declared inside main.
        // This SHADOWS the class variable 'a' — from this line onward,
        // any plain reference to 'a' inside main refers to THIS local one,
        // not the class variable. The class variable still exists, just hidden.
        int a = 20;

        System.out.println(a);            // 20 — local variable wins (shadowing in effect)
        printOldA(); // calling a separate method — jumps out of main's scope entirely
    }

    // Separate method, NOT nested inside main.
    // Has no local variable named 'a' of its own.
    static void printOldA() {
        // No shadowing here — 'a' resolves directly to the class variable,
        // because there's no local 'a' in THIS method's scope to hide it.
        System.out.println(a); // 10 — class variable, untouched by main's local shadow
    }
}