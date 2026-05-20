import java.util.Scanner;

public class Fifteenth_Ques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three sides of a triangle :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a==b&&b==c)
        {
            System.out.println("The triangle is Equilateral Triangle");
        }
        else if(a==b|| b==c || c==a)
        {
            System.out.println("The triangle is isoscles ");
        }
        else if(a != b && b != c && a != c)
        {
            System.out.println("The triangle is scalene ");
        }
    }
}
