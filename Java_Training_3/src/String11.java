import java.util.Scanner;

public class String11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1 :");
        String str = sc.nextLine();
        String rev="";
        for (int i = str.length()-1; i>=0; i--) {
            rev=rev+str.charAt(i);
        }
        if(rev.equals(str))
        {
            System.out.println("String is a Palindrome");
        }
        else {
            System.out.println("String is not a Palindrome");
        }
    }
}

