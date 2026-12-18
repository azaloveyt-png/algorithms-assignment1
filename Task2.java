import java.util.Scanner;

public class Task2 {
    static long calls = 0;

    static int maxArr(int[] a, int i) {
        calls++;
        if (i == a.length - 1) return a[i];
        return Math.max(a[i], maxArr(a, i + 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        if (len <= 0) {
            System.out.println("Error: array is empty");
            return;
        }
        int[] a = new int[len];
        for (int i = 0; i < len; i++) a[i] = sc.nextInt();
        System.out.println(maxArr(a, 0));
        System.out.println("calls: " + calls);
    }
}
