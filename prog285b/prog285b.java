package prog285b;

import java.util.Scanner;
import java.io.File;

public class prog285b {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("prog285b/prog285b.txt"));
            System.out.println(
                    "Salesperson's Number         Product-Line Code             Total sales                Commissions");
            while (input.hasNext()) {
                int number = input.nextInt();
                int code = input.nextInt();
                double sales = input.nextDouble();
                things f = new things(number, code, sales);
                f.calc();
                if (f.getcomm() == 0.0) {
                    System.out.println("          " + number + "                          " + code
                            + "                       " + sales + "                     " + " Bad Code");
                } else {
                    System.out.println("          " + number + "                          " + code
                            + "                       " + sales + "                     " + f.getcomm());
                }
            }

        } catch (Exception e) {
            System.out.println("No file found");
        }
    }
}