abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

public class Q44 {
    public static void main(String[] args) {
        Animal d = new Dog();
        d.sound();
    }
}
