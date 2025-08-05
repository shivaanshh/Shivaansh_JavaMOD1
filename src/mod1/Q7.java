class Person {
    String name;
    Person(String name) {
        this.name = name;
    }

    Person() {
        this("Unknown");
    }

    public void display() {
        System.out.println("Person name: " + name);
    }
}

class Employee extends Person {
    String company;
    Employee(String name, String company) {
        super(name);
        this.company = company;
    }

    public void display() {
        super.display();
        System.out.println("Employee works at: " + company);
    }
}

public class Q7 {
    public static void main(String[] args) {
        Person p = new Person("Alice");
        p.display();
        Employee e = new Employee("Bob", "ABC Corp");
        e.display();
    }
}
