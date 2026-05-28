import java.util.Scanner;

public class dice {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        int counter = 0;
        for (int x = 1; x <= 6; x++) {
            for (int y = 1; y <= 6; y++) {
                for (int z = 1; z <= 6; z++) {
                    if (x + y + z == number) {
                        counter++;
                    }
                }
            }
        }
        System.out.println("There are " + counter + " possible ways to get " + number);
        input.close();
    }
}
