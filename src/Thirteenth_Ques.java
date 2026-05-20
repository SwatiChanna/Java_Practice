import java.util.Scanner;

public class Thirteenth_Ques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number :");
        int num = sc.nextInt();

        if(num%2==0)
        {
            System.out.println("Number is Even number");
        }
        else
        {
            System.out.println("Number is Oddd number");
        }
    }
}
