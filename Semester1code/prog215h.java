import java.util.Scanner;
import java.io.File;

public class prog215h {

    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("prog215h.txt"));
            while (input.hasNext()) {
                double highest = 0;
                double lowest = 1000000;
                double sum = 0;
                double average = 0;
                double currentnumber = 0;
                String name = input.nextLine();
                System.out.println(name);
                for (int x = 0; x < 8; x++) {
                    currentnumber = input.nextDouble();
                    if (currentnumber > highest) {
                        highest = currentnumber;
                    }
                    if (currentnumber < lowest) {
                        lowest = currentnumber;
                    }
                    sum += currentnumber;
                    System.out.println(currentnumber + " ");
                }
                    sum = sum - highest - lowest;
                    average = sum / 6;
                    average = (int)(average * 100 + 0.5) / 100.0;
                    System.out.println(" = " + average);
                if (input.hasNextLine()) {
                    input.nextLine();
                }
            }
        } catch (Exception e) {
            System.out.println("No file found.");
        }

    }
}
