import java.util.Scanner;
import java.io.File;
public class prog470b {
    public static void main(String[]arg){
        try{
            Scanner input = new Scanner(new File("Semester1code/prog464a.txt"));
            int[][] a = new int[5][5];
            while(input.hasNext()){
                for (int x = 0; x < a.length; x++){
                    for (int y = 0; y< a[0].length; y++){
                        a[x][y] = input.nextInt();
                    }
                }
            }
            int mainsum =0;
            for(int x = 0; x < a.length; x++){
                mainsum = a[x][x] + mainsum;
            }
            int othersum = 0;
            for(int x = 0; x < a.length; x++){
                
                othersum = a[x][4-x] + othersum;
            }
            System.out.println("Main Diagonal Sum: " + mainsum);
            System.out.println("Main Diagonal Sum: " + othersum);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
