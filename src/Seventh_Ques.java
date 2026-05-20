import java.util.*;
public class Seventh_Ques {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any two numbers :");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int temp;
        temp=x;
        x=y;
        y=temp;
        System.out.println(x +" "+y);
    }
}
