import java.io.File;
import java.util.Scanner;


public class prog260a {
    public static void main(String[]arg){
        try {
            Scanner input = new Scanner(new File("Semester1code/prog260a.txt"));
            int cnt10 = 0;
            int cnt11 = 0;
            int cnt12 = 0;
            while (input.hasNext()){
            int students = input.nextInt();

            if (students == 10) {
                cnt10 ++;
            }
            else if (students == 11) {
                cnt11 ++;
            }
            else if (students == 12) {
                cnt12 ++;
            }
        }
            System.out.println("Class Number");
            System.out.println(" 10      " + cnt10);
            System.out.println(" 11      " + cnt11);
            System.out.println(" 12      " + cnt12);
        } catch (Exception e) {
            System.out.println ("no file found");
        }
        

    }
}
