class Animal {
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    public void makeSound() {
        System.out.println("Meow");
    }
}

public class Q2 {
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        myAnimal.makeSound();
        myAnimal = new Dog();
        myAnimal.makeSound();
        myAnimal = new Cat();
        myAnimal.makeSound();
    }
}
