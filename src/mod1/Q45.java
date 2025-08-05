final class A {}
class B {
    final void show() {
        System.out.println("Final method");
    }
}

public class Q45 {
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }
}
