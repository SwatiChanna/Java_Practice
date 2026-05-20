import java.util.*;
public class Fourth_Ques {
    public static void ThirdAngle(int fa,int sa)
    {
        int ta=180-(fa+sa);
        System.out.println("Third angle="+ta);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr any two angles of triangle :");
        int firan=sc.nextInt();
        int secan=sc.nextInt();
        Fourth_Ques.ThirdAngle(firan,secan);
    }
}
