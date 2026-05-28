import java.util.Scanner;

public class prog58t {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter purchase Price: ");
        double purchase = s.nextDouble();
        System.out.print("Enter amount received: ");
        double amount = s.nextDouble();
        double change = amount - purchase;
        System.out.print("Change due: " + change);
        int dollars = dollar(change);
        change = change - dollars;
        int quaters =  quarter(change);
        change = change - quaters*0.25;
        int dimes = dime(change);
        change = change - dimes*0.1;
        int nickels = nickels(change);
        change = change - nickels*0.05;
        printchange(dollars,quaters,dimes,nickels,(int)(change*100));

      s.close();  
    }

    public static int dollar(double c) {

        int d = (int) c;
        return d;
    }
    public static int quarter(double c){
        int q = (int)(c/0.25);
        return q;
    }
    public static int dime(double c){
        int d = (int)(c/0.1);
        return d;
    }
    public static int nickels(double c){
        int n = (int)(c/0.05);
        return n;
    }
    public static void printchange(int dollar, int quarters, int dimes, int nickels, int pennies){
        System.out.println("----------------------");
        System.out.println("Dollars : " + dollar);
        System.out.println("Quarters : " + quarters);
        System.out.println("Dimes : " + dimes);
        System.out.println("Nickels : " + nickels);
        System.out.println("Pennies : " + pennies);
        System.out.println("----------------------");
    }
    
}
