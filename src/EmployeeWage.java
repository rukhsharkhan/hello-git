
import java.util.Random;

public class EmployeeWage {

    static int rate = 20;
    static int hrs = 8;
    static int days = 20;

    static int wage(int h) {
        return h * rate;
    }

    static void check() {

        Random r = new Random();
        int a = r.nextInt(2);

        if (a == 1) {
            System.out.println("Present");
        } else {
            System.out.println("Absent");
        }
    }

    static void dailyWage() {

        Random r = new Random();
        int a = r.nextInt(2);

        if (a == 1) {
            System.out.println("Daily Wage: " + wage(hrs));
        } else {
            System.out.println("Daily Wage: 0");
        }
    }

    static void partTime() {
        System.out.println("Part Time Wage: " + wage(8));
    }

    static void monthlyWage() {

        int w = 0;

        for (int i = 1; i <= days; i++) {
            w = w + wage(hrs);
        }

        System.out.println("Monthly Wage: " + w);
    }

    static void totalWage() {

        int w = 0;
        int d = 0;
        int h = 0;

        while (d < 20 && h < 100) {

            int workingHours = Math.min(hrs, 100 - h);

            w = w + wage(workingHours);
            h = h + workingHours;
            d++;
        }

        System.out.println("Total Days: " + d);
        System.out.println("Total Hours: " + h);
        System.out.println("Total Wage: " + w);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation");

        int ch = 5;

        switch (ch) {

            case 1:
                check();
                break;

            case 2:
                dailyWage();
                break;

            case 3:
                partTime();
                break;

            case 4:
                monthlyWage();
                break;

            case 5:
                totalWage();
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
