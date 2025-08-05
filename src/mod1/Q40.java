public class Q40 {
    static void staticMethod() {
        System.out.println("Static method");
    }
    void instanceMethod() {
        System.out.println("Instance method");
    }

    public static void main(String[] args) {
        staticMethod();
        Q40 obj = new Q40();
        obj.instanceMethod();
    }
}
