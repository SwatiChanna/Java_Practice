import java.util.*;
public class Sixth_Ques {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Eneter P,T & R to calculate Simple Interest:");
        float P=sc.nextInt();
        float T=sc.nextInt();
        float R=sc.nextInt();

        float SI=(P*T*R)/100;
        System.out.println("Simple Interest="+SI);
    }
}
