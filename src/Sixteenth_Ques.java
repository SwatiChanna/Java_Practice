import java.sql.SQLOutput;
import java.util.Scanner;

public class Sixteenth_Ques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number :");
        int a = sc.nextInt();

        if(a>0)
        {
            System.out.println("The number is positive");
        }
        else if(a<0)
        {
            System.out.println("The number is negative ");
        }
        else if(a==0)
        {
            System.out.println("The number is zero");
        }
    }
}
