import java.util.Scanner;

public class String4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String1 :");
        String str = sc.nextLine();
        System.out.println("Enter the String2 :");
        String str1 = sc.nextLine();
        System.out.println("With == Operator:");
       if(str==str1){
            System.out.println("Both are equal");
        }
        else {
            System.out.println("Not equal ");
        }

        System.out.println("\n With equals()");
        if (str.equals(str1)) {
            System.out.println("Both are equal");
        }
        else {
            System.out.println("Not equal ");
        }
        System.out.println("\n With equalswithignorecase()");
        if (str.equalsIgnoreCase(str1)) {
            System.out.println("Both are equal");
        }
        else {
            System.out.println("Not equal ");
        }

    }
}
