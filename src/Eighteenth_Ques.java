import java.util.*;
public class Eighteenth_Ques {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic, hra, da, gross;

        basic = sc.nextDouble();

        // Salary <= 10000
        if (basic <= 10000) {

            hra = basic * 0.20;
            da = basic * 0.80;
        }

        // Salary <= 20000
        else if (basic <= 20000) {

            hra = basic * 0.25;
            da = basic * 0.90;
        }

        // Salary > 20000
        else {

            hra = basic * 0.30;
            da = basic * 0.95;
        }

        gross = basic + hra + da;

        System.out.println("HRA = " + hra);
        System.out.println("DA = " + da);
        System.out.println("Gross Salary = " + gross);
    }
}

