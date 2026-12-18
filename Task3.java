import java.util.Scanner;

public class Task3 {
    static long calls = 0;

    static long power1(long a, long n, long m) {
        calls++;
        if (n == 0) return 1 % m;
        return (a * power1(a, n - 1, m)) % m;
    }

    static long power2(long a, long n, long m) {
        calls++;
        if (n == 0) return 1 % m;
        long h = power2(a, n / 2, m);
        long r = (h * h) % m;
        if (n % 2 == 1) r = (r * a) % m;
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();
        if (m <= 0 || n < 0) {
            System.out.println("Error: m must be > 0 and n must be >= 0");
            return;
        }
        a = ((a % m) + m) % m;

        calls = 0;
        long r2 = power2(a, n, m);
        System.out.println("power2: " + r2 + " calls: " + calls);

        calls = 0;
        try {
            long r1 = power1(a, n, m);
            System.out.println("power1: " + r1 + " calls: " + calls);
        } catch (StackOverflowError e) {
            System.out.println("power1: StackOverflowError");
        }
    }
}
