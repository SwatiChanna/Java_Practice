import java.util.Scanner;

public class Elevent_Ques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number :");
        int num=sc.nextInt();
        int add=0,sq,sqldigit;
        // 9 --> 9*9 =81 ; 8+1=9
        sq = num * num;
        while(sq>0) {
            sqldigit = sq % 10;
            add = add + sqldigit;
            sq = sq / 10;
        }
        if(add==num)
        {
            System.out.println("The number is  Neon Number");
        }
        else
        {
            System.out.println("The number is not Neon Number");
        }

    }
}
