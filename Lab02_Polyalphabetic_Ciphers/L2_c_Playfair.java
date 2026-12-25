import java.util.*;

public class L2_c_Playfair {
    static String run(String t, String k, int d) {
        String r = "";
        for (int i = 0; i < t.length(); i += 2) {
            int a = k.indexOf(t.charAt(i)), b = k.indexOf(t.charAt(i + 1));
            int ra = a / 5, ca = a % 5, rb = b / 5, cb = b % 5;
            if (ra == rb) {
                ca = (ca + d) % 5;
                cb = (cb + d) % 5;
            } else if (ca == cb) {
                ra = (ra + d) % 5;
                rb = (rb + d) % 5;
            } else {
                int x = ca;
                ca = cb;
                cb = x;
            }
            r += k.charAt(ra * 5 + ca);
            r += k.charAt(rb * 5 + cb);
        }
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Key (uppercase): ");
        String key = sc.next().replace('J', 'I') + "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        String table = "";
        for (char c : key.toCharArray()) if (table.indexOf(c) < 0) table += c;
        System.out.print("Message (uppercase): ");
        String m = sc.next().replace('J', 'I');
        String p = "";
        int i = 0;
        while (i < m.length()) {
            char a = m.charAt(i), b = i + 1 < m.length() ? m.charAt(i + 1) : 'X';
            if (a == b) {
                b = 'X';
                i++;
            } else i += 2;
            p += "" + a + b;
        }
        String e = run(p, table, 1);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + run(e, table, 4));
    }
}
