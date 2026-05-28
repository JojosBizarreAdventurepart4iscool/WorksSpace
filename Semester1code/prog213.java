import java.util.Scanner;
import java.io.File;

public class prog213 {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("prog213e.txt"));
            int[] a = { 0, 0, 0, 0, 0, };
            double total = 0;
            int temp;
           while(input.hasNext()){
             temp = input.nextInt();
                if (temp <20){
                    a[0] ++;
                    total ++;
                }
                else if(temp == 20 || temp <=39){
                    a[1] ++;
                    total ++;
                }
                else if(temp == 40 || temp <=59){
                    a[2] ++;
                    total ++;
                }
                else if(temp == 60 || temp <=79){
                    a[3] ++;
                    total ++;
                }
                else if (temp >79){
                    a[4] ++;
                    total ++;
                }
            }
            System.out.println(total);
            double yup = (a[0]/total) * 100;
            double yes = a[1]/total * 100;
            double yeah = a[2]/total * 100;
            double something = a[3]/total * 100;
            double someone = a[4]/total * 100;

            double who = (double) ((int)(yup*100+0.5))/100.0;
            double what = (double) ((int)(yes*100+0.5))/100.0;
            double where = (double) ((int)(yeah*100+0.5))/100.0;
            double when = (double) ((int)(something*100+0.5))/100.0;
            double why = (double) ((int)(someone*100+0.5))/100.0;
            
            System.out.print(" Age");
            System.out.print(" Distribution");
            System.out.println(" Percentage");
            System.out.println("<20       " + a[0] + "          " +who);
            System.out.println("20-39     " + a[1] + "          " + what);
            System.out.println("40-59     "+ a[2] + "          " + where);
            System.out.println("60-79     "+ a[3] + "          " + when);
            System.out.println(">79       "+ a[4] + "          " + why); 
        } catch (Exception e) {
            System.out.println("no file found");
        }

    }
}
