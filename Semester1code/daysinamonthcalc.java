import java.util.Scanner;

public class daysinamonthcalc {

    public static void main(String[] args) {
        Scanner Input = new Scanner(System.in);

        System.out.print("What's Your name?");
        String Name = Input.next();

        System.out.print("What is the Month? (1-12)");
        int Month = Input.nextInt();

        System.out.print("What is the Year?");
        int Year = Input.nextInt();

        System.out.println("Hello " + Name);

        if (Month == 1) {
            System.out.println("Januray " + Year + " has 31 Days.");
        } else if (Month == 2) {
            System.out.println("February " + Year + " has 29 Days.");
        } else if (Month == 3) {
            System.out.println("March " + Year + " has 31 Days.");
        } else if (Month == 4) {
            System.out.println("April " + Year + " has 31 Days.");
        } else if (Month == 5) {
            System.out.println("May " + Year + " has 31 Days.");
        } else if (Month == 6) {
            System.out.println("June " + Year + " has 30 Days.");
        } else if (Month == 7) {
            System.out.println("July " + Year + " has 31 Days.");
        } else if (Month == 8) {
            System.out.println("August " + Year + " has 31 Days.");
        } else if (Month == 9) {
            System.out.println("September " + Year + " has 30 Days.");
        } else if (Month == 10) {
            System.out.println("October " + Year + " has 31 Days.");
        } else if (Month == 11) {
            System.out.println("November " + Year + "has 30 Days.");
        } else if (Month == 12) {
            System.out.println("December" + Year + "Has 31 Days.");
        } else {
            System.out.println("Invalid Month Entered. Please enter a number between 1 and 12.");
        }
        Input.close();
    }
}
