class MathOperations {
    public int add(int a, int b) {
        return a + b;
    }
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Base {
    public void show() {
        System.out.println("Show from Base class");
    }
}

class Derived extends Base {
    public void show() {
        System.out.println("Show from Derived class");
    }
}

public class Q4 {
    public static void main(String[] args) {
        MathOperations mop = new MathOperations();
        System.out.println("Sum of 5 and 3: " + mop.add(5, 3));
        System.out.println("Sum of 1, 2 and 3: " + mop.add(1, 2, 3));

        Base obj = new Base();
        obj.show();
        obj = new Derived();
        obj.show();
    }
}
