import java.util.Scanner;
import java.io.File;

public class prog402a {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("prg402a.txt"));
            int[] ids = new int[21];
            int[] scores = new int[21];
            for (int x = 0; x < 21; x++) {
                ids[x] = input.nextInt();
                scores[x] = input.nextInt();
            }
            double average = 0;
            for (int x = 0; x < scores.length; x++) {
                average += scores[x];
            }
            average = average / scores.length;
            double roundedavg = ((double) ((int) (average * 100 + 0.5))) / 100;

            System.out.println("ID      " + "Score        " + "Diff");

            for (int x = 0; x < ids.length; x++) {
                System.out.println(ids[x] + "     " + scores[x] + "     " + (scores[x] - roundedavg));
            }

            System.out.println(" ");
            System.out.println("Average Score = " + roundedavg);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
