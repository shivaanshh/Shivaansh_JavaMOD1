class Animal {
    void sound() {
        System.out.println("Animal");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow");
    }
}

public class Q46 {
    public static void main(String[] args) {
        Animal a = new Cat();
        a.sound();
    }
}
