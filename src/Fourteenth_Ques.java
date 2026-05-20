import java.util.Scanner;

public class Fourteenth_Ques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three sides of a triangle :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("The triangle is valid ");
        } else {
            System.out.println("The triangle is not valid ");
        }


    }
}
