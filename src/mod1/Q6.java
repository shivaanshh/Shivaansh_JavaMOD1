interface Printable {
    void print();
}

interface Showable {
    void show();
}

class DemoClass implements Printable, Showable {
    public void print() {
        System.out.println("Printing message");
    }

    public void show() {
        System.out.println("Showing message");
    }
}

public class Q6 {
    public static void main(String[] args) {
        DemoClass obj = new DemoClass();
        obj.print();
        obj.show();
    }
}
