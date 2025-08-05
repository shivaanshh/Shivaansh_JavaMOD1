final class FinalDemo {
    public void display() {
        System.out.println("Final class method");
    }
}

class Base {
    public final void show() {
        System.out.println("Final method in Base");
    }
}

public class Q10 {
    public static void main(String[] args) {
        final int constant = 100;
        System.out.println("Final variable: " + constant);

        Base b = new Base();
        b.show();

        FinalDemo fd = new FinalDemo();
        fd.display();
    }
}
