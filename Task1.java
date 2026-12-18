import java.util.Scanner;

public class Task1 {
    static long calls = 0;

    static long digitSum(long n, int b) {
        calls++;
        if (n == 0) return 0;
        return (n % b) + digitSum(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int b = sc.nextInt();
        if (b < 2) {
            System.out.println("Error: base must be >= 2");
            return;
        }
        if (n < 0) n = -n;
        long result = digitSum(n, b);
        System.out.println(result);
        System.out.println("calls: " + calls);
    }
}
