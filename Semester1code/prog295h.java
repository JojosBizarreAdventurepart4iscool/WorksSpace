import java.io.File;
import java.util.Scanner;


public class prog295h {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("prog295h.txt"));

            while(input.hasNext()){
            int target = 0;
            target = input.nextInt();
            int[] n = new int[input.nextInt()];

            for (int x = 0; x < n.length; x++) {
                n[x] = input.nextInt();
            }
            for (int x = 0; x < n.length; x++) {
                for (int y = x+1; y < n.length; y++) {
                    if (n[x] + n[y] == target) {
                       System.out.println(n[x] + " " + n[y] + " found at position " + (x+1) + " " + (y+1));
                    }
                }
            }
        }
        } catch (Exception e) {
            System.out.println("no file found");
        }
    }
}
