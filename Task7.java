import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    static void generate(char[] s, int pos) {
        calls++;
        if (pos == s.length) {
            System.out.println(new String(s));
            return;
        }
        s[pos] = '0';
        generate(s, pos + 1);
        s[pos] = '1';
        generate(s, pos + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Error: n must be >= 0");
            return;
        }
        if (n > 25) {
            System.out.println("Error: n is too large, output would have 2^n strings");
            return;
        }
        generate(new char[n], 0);
        System.out.println("calls: " + calls);
    }
}
