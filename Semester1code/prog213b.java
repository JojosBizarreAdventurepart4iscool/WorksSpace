import java.io.File;
import java.util.Scanner;

public class prog213b {
    public static void main(String[] arg) {
        try {
            Scanner Input = new Scanner(new File("prog213b.txt"));
            while (Input.hasNext()) {
                int quantity = 0;
                double cost = 0;
                double amount = 0;

                quantity = Input.nextInt();
                if (quantity < 99 || quantity == 99) {
                    cost = 5.95;
                }
                else if (quantity >= 100 && quantity <= 199) {
                    cost = 5.75;
                }
                else if (quantity >= 200 && quantity <= 299) {
                    cost = 5.40;
                } else {
                    cost = 5.15;
                }

                amount = quantity * cost;
                amount = (int) (amount * 100 + 0.5) / 100.0;

                System.out.println("Quantity = " + quantity);
                System.out.println("Price = " + cost);
                System.out.println("Amount due = " + amount);
            }
        } catch (Exception e) {
            System.out.print("File not Found");
        }

    }
}
