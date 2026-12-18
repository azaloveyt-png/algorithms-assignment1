import java.util.Scanner;

public class Task6 {
    static long calls = 0;

    static long hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) return 0;
        long c = hanoi(n - 1, from, via, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        c++;
        c += hanoi(n - 1, via, to, from);
        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Error: n must be >= 0");
            return;
        }
        long moves = hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}
