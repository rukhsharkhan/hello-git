import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The value of n");
        int n = sc.nextInt();
        if (n>=0&&n<31)
        {
            for(int i =0;i<=n;i++)
            {
                double p= Math.pow(2,i);
                System.out.println("2^"+i +"="+p);
            }
        }
        else {
            System.out.println("invalid input");
        }
    }

}
