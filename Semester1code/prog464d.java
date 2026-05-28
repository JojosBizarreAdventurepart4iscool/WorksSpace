import java.util.Scanner;
import java.io.File;

public class prog464d {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("Semester1code/prog464a.txt"));
            int[][] a = new int[5][5];
            int[][] b = new int[5][5];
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
            System.out.println("Transpose");
            System.out.println("");

            for (int r = 0; r < a.length; r++) {
                for (int c = 0; c < a[0].length; c++) {

                    b[r][c] = a[r][c];
                    System.out.println(b[r][c] + " ");
                }
                System.out.println("");
            }

        } catch(Exception e) {
            
            System.out.println(e);
        }
    }
}


