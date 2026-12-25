import java.util.Scanner;

public class L1_Caesar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = 3;
        System.out.print("Enter a message: ");
        String s = sc.nextLine();
        int l = s.length();
        char[] arr = s.toCharArray();
        for (int i = 0; i < l; i++) {
            char ch = arr[i];

            int a = (int) ch;
            if (ch >= 'A' && ch <= 'Z') {
                a = ((a - 'A' + k) % 26) + 'A';
            } else if (ch >= 'a' && ch <= 'z') {
                a = ((a - 'a' + k) % 26) + 'a';
            }
            ch = (char) a;
            arr[i] = ch;
        }
        System.out.print(arr);
        sc.close();
    }
}