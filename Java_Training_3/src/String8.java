import java.util.Scanner;

public class String8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1 :");
        String str = sc.nextLine();
        int v_count = 0, c_count = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                v_count++;
            } else {
                c_count++;
            }
        }
        System.out.println("vowels=" + v_count);
        System.out.println("consonents=" + c_count);
    }
}
