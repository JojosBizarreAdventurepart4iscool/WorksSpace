import java.util.Scanner;
import java.io.File;

public class prog470c {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("Semester1code/prog464a.txt"));
            int[][] a = new int[5][5];
            int[][] b = new int[6][6];
            System.out.println("Original Matrix");
            System.out.println("");
            while (input.hasNext()) {
                for (int r = 0; r < a.length; r++) {
                    for (int c = 0; c < a[0].length; c++) {
                        a[r][c] = input.nextInt();
                        System.out.print(a[r][c] + "    ");
                    }
                    System.out.println("");
                }
            }
            System.out.println("");
            System.out.println("With totals");
            System.out.println("");
            for (int r = 0; r < a.length; r++) {
                for (int c = 0; c < a[0].length; c++) {

                    b[r][c] = a[r][c];
                }
            }

            for (int c = 0; c < b.length; c++) {
                int row = 0;
                for (int r = 0; r < b.length; r++) {
                    row = b[r][c] + row;
                }
                b[5][c] = row;

            }
            for (int r = 0; r < a.length; r++) {
                int column = 0;
                for (int c = 0; c < a.length; c++) {
                    column = b[r][c] + column;
                }
                b[r][5] = column;
            }
            b[5][5] = b[5][1] + b[5][2] + b[5][3] + b[5][4] + b[5][0];

            for (int r = 0; r < b.length; r++) {
                for (int c = 0; c < b[r].length; c++) {
                    System.out.print(b[r][c] + "    ");
                }
                System.out.println("");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
