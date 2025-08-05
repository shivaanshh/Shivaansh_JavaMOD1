class AccessModifierDemo {
    public int publicVar = 1;
    protected int protectedVar = 2;
    int defaultVar = 3;
    private int privateVar = 4;

    public void display() {
        System.out.println("Public: " + publicVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Default: " + defaultVar);
        System.out.println("Private: " + privateVar);
    }
}

public class Q9 {
    public static void main(String[] args) {
        AccessModifierDemo obj = new AccessModifierDemo();
        obj.display();
    }
}
