import java.util.Scanner;

public class String7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1 :");
        String str = sc.nextLine();
        String result = "";
        int a_count = 0, d_count = 0, s_count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
                a_count++;
            } else if (ch >= '0' && ch <= '9') {
                d_count++;
            } else {
                s_count++;
            }
        }
        System.out.println("Count of Alphabets=" + a_count);
        System.out.println("Count of Digits=" + d_count);
        System.out.println("Count of Special Characters=" + s_count);
    }
}
