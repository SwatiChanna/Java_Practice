import java.util.Scanner;

public class String3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1 :");
        String str = sc.nextLine();
        System.out.println("Enter the String2 :");
        String str1 = sc.nextLine();
        System.out.println("With + Operator: ");
        String str2 = str + str1;
        System.out.println(str2);

        System.out.println("with Concat():");
        String str3= str.concat(str1);
        System.out.println(str3);
    }
}
