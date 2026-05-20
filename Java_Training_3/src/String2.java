import java.util.Scanner;

public class String2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :");
        String str = sc.nextLine();
        String str2=" ";
        int temp;
        for (int i = 0; i < str.length(); i++) {
            str2 = str2 + str.charAt(i);
        }
        System.out.println(str2);
    }
}
