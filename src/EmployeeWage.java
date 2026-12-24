
import java.util.Random;
class Employee {
    int rate = 20;
    int hrs = 8;
    int days = 20;
    int wage(int h) {
        return h * rate;
    }
    void check() {
        Random r = new Random();
        int a = r.nextInt(2);

        if (a == 1) {
            System.out.println("Present");
        } else {
            System.out.println("Absent");
        }
    }
    void dailyWage() {
        Random r = new Random();
        int a = r.nextInt(2);
        if (a == 1) {
            System.out.println("Daily Wage: " + wage(hrs));
        } else {
            System.out.println("Daily Wage: 0");
        }
    }
    void partTime() {
        System.out.println("Part Time Wage: " + wage(8));
    }
    void monthlyWage() {
        int w = 0;

        for (int i = 1; i <= days; i++) {
            w = w + wage(hrs);
        }

        System.out.println("Monthly Wage: " + w);
    }
    void totalWage() {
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
}
public class EmployeeWage {
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation");
        Employee e = new Employee();
        int ch = 5;
        switch (ch) {
            case 1:
                e.check();
                break;
            case 2:
                e.dailyWage();
                break;
            case 3:
                e.partTime();
                break;
            case 4:
                e.monthlyWage();
                break;
            case 5:
                e.totalWage();
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}
