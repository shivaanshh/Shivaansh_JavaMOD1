class Box {
    double width, height, depth;
    Box() {
        width = height = depth = 1.0;
    }

    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    double volume() {
        return width * height * depth;
    }
}

public class Q8 {
    public static void main(String[] args) {
        Box box1 = new Box();
        Box box2 = new Box(2.0, 3.0, 4.0);
        System.out.println("Volume of box1: " + box1.volume());
        System.out.println("Volume of box2: " + box2.volume());
    }
}
