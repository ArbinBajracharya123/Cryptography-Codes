import java.util.*;

public class L2_b_VigVerOTP {
    static String seq(int n) {
        String k = "";
        for (int i = 0; i < n; i++) k += (char) ('A' + i % 26);
        return k;
    }

    static String real(int n) {
        String k = "";
        for (int i = 0; i < n; i++) k += "REAL".charAt(i % 4);
        return k;
    }

    static String shift(String t, String k, int s) {
        String r = "";
        for (int i = 0; i < t.length(); i++)
            r += (char) ('A' + ((t.charAt(i) - 'A') + s * (k.charAt(i) - 'A') + 26) % 26);
        return r;
    }

    static int[] xor(int[] t, String k) {
        int[] r = new int[t.length];
        for (int i = 0; i < t.length; i++) r[i] = t[i] ^ (k.charAt(i) - 'A');
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Message (uppercase): ");
        String m = sc.next();
        int n = m.length();
        String k = seq(n);
        String vk = real(n);

        System.out.println("\nVigenere Key: " + vk);
        String v = shift(m, vk, 1);
        System.out.println("Vigenere Encrypted: " + v);
        System.out.println("Vigenere Decrypted: " + shift(v, vk, -1));

        System.out.println("\nVernam Key: " + k);

        int[] t = new int[n];
        for (int i = 0; i < n; i++) t[i] = m.charAt(i) - 'A';
        int[] e = xor(t, k);
        System.out.println("Vernam Encrypted: " + Arrays.toString(e));
        int[] d = xor(e, k);
        String vd = "";
        for (int x : d) vd += (char) ('A' + x);
        System.out.println("Vernam Decrypted: " + vd);

        String m2;
        do {
            System.out.print("\nOTP message (uppercase, length " + n + "): ");
            m2 = sc.next();
        } while (m2.length() != n);
        List<Character> l = new ArrayList<>();
        for (char c : k.toCharArray()) l.add(c);
        String ok;
        do {
            Collections.shuffle(l);
            ok = "";
            for (char c : l) ok += c;
        } while (ok.equals(k) && n > 1);
        System.out.println("OTP Key: " + ok);
        String o = shift(m2, ok, 1);
        System.out.println("OTP Encrypted: " + o);
        System.out.println("OTP Decrypted: " + shift(o, ok, -1));
    }
}
