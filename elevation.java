import java.util.Scanner;

public class elevation {
    public static void solution(Scanner scanner) {
        System.out.println("Put 10 Positive Numbers In:");
        String first_line = scanner.nextLine();
        System.out.println("");
        String[] a = first_line.split(" ");
        int smallest = Integer.parseInt(a[0]);
        int biggest = Integer.parseInt(a[0]);
        for (int x = 1; x < a.length; x++) {
            if (smallest > Integer.parseInt(a[x])) {
                smallest = Integer.parseInt(a[x]);
            }
        }
        for (int x = 1; x < a.length; x++) {

            if (biggest < Integer.parseInt(a[x])) {
                biggest = Integer.parseInt(a[x]);
            }
        }
        System.out.println("");
        System.out.print(biggest - smallest);

    }

    // ===== DO NOT MODIFY BELOW THIS LINE =====
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        solution(scanner);
        scanner.close();
    }
}
