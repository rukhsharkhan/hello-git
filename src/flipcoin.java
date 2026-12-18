import java.util.Random;
import java.util.Scanner;

public class flipcoin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r=new Random();
        System.out.println("Enter the no. of flips");
        int n=sc.nextInt();
        int h=0;
        int t=0;
        for(int i=0;i<=n;i++) {
            double f = r.nextDouble();
            if (f < 0.5) {
                System.out.println("tails");
                t++;

            } else {
                System.out.println("heads");
                h++;
            }
        }
        double hp=(h*100)/n;
        double tp=(t*100)/n;
        System.out.println("tails percentage "+tp+"%");
        System.out.println("heads percentage "+hp+"%") ;
    }
}
