import java.util.Scanner;

public class prog166g {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter # of Rows: ");
        int target = input.nextInt();
        System.out.println("");
        for(int x = 1; x <= target; x++){
             row(x);
        } 
         input.close();   
    }

    public static void row(int t) {
        for (int m = 1; m <= t; m++) {
                int current = t * m;
                System.out.print(""+ current + ' ');
        }
                System.out.println("");
    }
   
}

