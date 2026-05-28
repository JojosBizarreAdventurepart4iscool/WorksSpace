import java.util.Scanner;

public class addevennumbers {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your test Value: ");
        int total = input.nextInt();
        int current = 0;
        int x = 2;

        while (current < total) {

            current += x;
            System.out.println(x + "  " + current);
            x += 2;

        }

        System.out.println("The sum of the even integers 0.." + (x-2) + " is >= to " + total);
        input.close();
    }
}
