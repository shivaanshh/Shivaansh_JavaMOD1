class Parent {
    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    void display() {
        super.display();
        System.out.println("Child");
    }
}

public class Q43 {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}
