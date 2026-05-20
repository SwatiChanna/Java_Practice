import java.util.*;
public class Fifth_Ques {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st subject Marks:");
        int first=sc.nextInt();
        System.out.println("Enter 2nd subject Marks:");
        int second=sc.nextInt();
        System.out.println("Enter 3rd subject Marks:");
        int third=sc.nextInt();
        System.out.println("Enter 4th subject Marks:");
        int fourth=sc.nextInt();
        System.out.println("Enter 5th subject Marks:");
        int fifth=sc.nextInt();

        float add=first+second+third+fourth+fifth;
        float per=(add/500)*100;
        System.out.println("Total Marks="+add);
        System.out.println("Percentage="+per);
    }
}
