import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // if-else
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n > 0) System.out.println("Positive");
        else if (n < 0) System.out.println("Negative");
        else System.out.println("Zero");

        // switch
        System.out.print("Enter day number (1-3): ");
        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            default -> System.out.println("Invalid day");
        }

        // for loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        sc.close();
    }
}
