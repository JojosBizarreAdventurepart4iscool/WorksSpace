import java.util.Scanner;
import java.io.File;

public class sumandaverage {
    public static void main(String[] args) {
        try {
            int sum = 0;
            double average = 0;
            int cnt = 0;
            Scanner scores = new Scanner(new File("prog155t.txt"));
            while (scores.hasNext()) {
                int firstscore = scores.nextInt();
                System.out.println(firstscore);
                cnt++;
                sum += firstscore;
            }
            average = (double) sum / cnt;
            average = (average*100+0.5)/100;
            System.out.println("Sum = " + sum + " ");
            System.out.println("Number of Scores = " + cnt + " ");
            System.out.println("Average =" + average + " ");

            scores.close();
        } catch (Exception e) {
            System.out.println(" Can't find file.");
        }

    }
}
