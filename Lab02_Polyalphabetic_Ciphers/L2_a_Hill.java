import java.util.*;

public class L2_a_Hill {
    static String f(String t, int a, int b, int c, int d) {
        String r = "";
        for (int i = 0; i < t.length(); i += 2) {
            int x = t.charAt(i) - 'A', y = t.charAt(i + 1) - 'A';
            r += (char) ('A' + (a * x + b * y) % 26);
            r += (char) ('A' + (c * x + d * y) % 26);
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Message (uppercase): ");
        String t = sc.next();
        if (t.length() % 2 == 1) t += "X";
        System.out.print("Key matrix (a b c d): ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt();
        int det = ((a * d - b * c) % 26 + 26) % 26;
        int inv = 0;
        for (int i = 1; i < 26; i++) if (det * i % 26 == 1) inv = i;
        if (inv == 0) {
            System.out.println("Key not invertible");
            return;
        }
        String e = f(t, a, b, c, d);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + f(e, inv * d % 26, (26 - inv * b % 26) % 26, (26 - inv * c % 26) % 26, inv * a % 26));
    }
}
