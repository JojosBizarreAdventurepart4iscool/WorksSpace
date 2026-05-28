package OtherCode;
import java.util.Scanner;

public class triangle1 {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        double a = 0;
        System.out.println("Enter B value");
        int b = input.nextInt();
        System.out.println("Enter C value");
        int c = input.nextInt();

        if (c > b) {
            a = (c * c);
            a -= (b * b);
            a = Math.sqrt(a);
            System.out.println("The A value equals" + " " + a);
        }
        else{
            System.out.println("Error");
        }
    }
}