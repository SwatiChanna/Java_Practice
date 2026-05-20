import java.util.*;
public class Third {
    public static void  Alloperations(int a,int b)
    {
        int add=a+b;
        int sub=a-b;
        int mult=a*b;
        float div=a/b;
        float mod=a%b;

        System.out.println("Addition="+add);
        System.out.println("Substraction="+sub);
        System.out.println("Multiplication="+mult);
        System.out.println("Division="+div);
        System.out.println("Mod="+mod);
    }

    public static void main(String[] srgs)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two integers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Third.Alloperations(a,b);
    }
}
