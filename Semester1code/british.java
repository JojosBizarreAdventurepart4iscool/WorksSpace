import java.util.Scanner;

public class british {
    
    
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Pounds: ");
        int pounds = input.nextInt();
        System.out.print("Enter Shillings: ");
        int shillings = input.nextInt();
        System.out.print("Enter Pence: ");
        int pence = input.nextInt();

        double decimalpounds = (shillings/20.0) + (pence/100.0) + pounds;
        decimalpounds = (double)((int)(decimalpounds*100+0.5))/100;

        System.out.println("Decimal Pounds = £" + decimalpounds);
input.close();


    }
}
