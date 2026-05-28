import java.util.Scanner;
import java.io.File;

public class prog465a {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("Semester1code/prog465a.txt"));
            int[][] a = new int[4][4];
            int[][] b = new int[4][4];
            int[][] c = new int[4][4];
            while (input.hasNext()) {
                for (int x = 0; x < a.length; x++) {
                    for (int y = 0; y < a[0].length; y++) {
                        a[x][y] = input.nextInt();
                    }
                }
                for (int x = 0; x < b.length; x++) {
                    for (int y = 0; y < b[0].length; y++) {
                        b[x][y] = input.nextInt();
                    }
                }
            }
            for (int x = 0; x < c.length; x++) {
                for (int y = 0; y < c[0].length; y++) {
                    if (a[x][y] > b[x][y]) {
                        c[x][y] = a[x][y];
                    } else {
                        c[x][y] = b[x][y];
                    }
                }

            }
            for (int x = 0; x < c.length; x++) {
                for (int y = 0; y < c[0].length; y++) {
                    System.out.print(c[x][y] + " ");
                }
                System.out.println("");
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
