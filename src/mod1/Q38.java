class Person {
    String name;
    Person(String n) {
        name = n;
    }
    Person(Person p) {
        name = p.name;
    }
}

public class Q38 {
    public static void main(String[] args) {
        Person p1 = new Person("John");
        Person p2 = new Person(p1);
        System.out.println("Copied name: " + p2.name);
    }
}
