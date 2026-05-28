import java.io.File;
import java.util.Scanner;

public class sorting {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("sorting.txt"));
            int[] a = new int[31];
            for (int x = 0; x < a.length; x++) {
                a[x] = input.nextInt();
            }
                for (int y = 0; y < a.length ; y++) {
            for (int x = 0; x < a.length-1; x++) {
                    if (a[x] > a[x+1]) {
                        int temp = a[x];
                        a[x] = a[x + 1];
                        a[x + 1] = temp;
                    }                
                }
            }
            for(int x = 0; x < a.length; x++){
                System.out.println(a[x]);
            }
            input.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
