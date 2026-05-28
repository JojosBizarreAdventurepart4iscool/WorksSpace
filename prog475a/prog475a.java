package prog475a;

import java.util.Scanner;
import java.io.File;

public class prog475a {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("prog475a/prog475a.txt"));
            Scanner input2 = new Scanner(new File("prog475a/475aData.txt"));
            String[][] flights = new String[6][6];
            System.out.println("          TO:");
            System.out.println("    1   2   3   4   5   6");
            while (input2.hasNext()) {
                int cnt = 1;
                for (int r = 0; r < flights.length; r++) {
                    System.out.print(cnt + "   ");
                    for (int c = 0; c < flights[0].length; c++) {
                        flights[r][c] = input2.next();
                        System.out.print(flights[r][c] + "   ");
                    }
                    System.out.println(" ");
                    cnt++;
                }
            }
            while (input.hasNext()) {
                System.out.println("");
                int customer = input.nextInt();
                System.out.println("Customer Number: " + customer);
                schedulecheck s = new schedulecheck(customer, input.nextInt());
                s.create();
                s.check(flights);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
