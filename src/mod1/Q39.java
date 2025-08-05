class Car {
    String model;
    int year;
    Car(String m, int y) {
        model = m;
        year = y;
    }
}

public class Q39 {
    public static void main(String[] args) {
        Car c = new Car("Toyota", 2022);
        System.out.println(c.model + " " + c.year);
    }
}
