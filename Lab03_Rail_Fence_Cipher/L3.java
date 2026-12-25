import java.util.*;

public class RailFence {

    static String encrypt(String t, int key) {
        String r = "";
        for (int i = 0; i < key; i++) {
            for (int j = i; j < t.length(); j += 2 * (key - 1)) {
                r += t.charAt(j);
                int k = j + 2 * (key - i - 1);
                if (i != 0 && i != key - 1 && k < t.length())
                    r += t.charAt(k);
            }
        }
        return r;
    }

    static String decrypt(String t, int key) {
        int n = t.length();
        char[] r = new char[n];
        int pos = 0;

        for (int i = 0; i < key; i++) {
            for (int j = i; j < n; j += 2 * (key - 1)) {
                r[j] = t.charAt(pos++);
                int k = j + 2 * (key - i - 1);
                if (i != 0 && i != key - 1 && k < n)
                    r[k] = t.charAt(pos++);
            }
        }
        return new String(r);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Msg: ");
        String t = sc.next();

        System.out.print("Depth >2: ");
        int key = sc.nextInt();

    

        String e = encrypt(t, key);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + decrypt(e, key));
    }
}