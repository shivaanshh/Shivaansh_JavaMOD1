import java.util.Scanner;

public class Q15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        boolean isPrime = true;
        int i = 2;
        while (i <= n / 2) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
            i++;
        }

        if (n <= 1) isPrime = false;
        System.out.println(n + (isPrime ? " is prime" : " is not prime"));
        sc.close();
    }
}
