import java.util.Scanner;

public class militarytime {

    public static void main(String[] arg) {
        Scanner input1 = new Scanner(System.in);

        System.out.print("Enter First Time:");
        int firsttime = input1.nextInt();
        System.out.print("Enter Second Time:");
        int secondtime = input1.nextInt();



        int Hours = (secondtime - firsttime) / 100 ; 
        int Minutes = (secondtime - firsttime) % 100;

        if (Minutes == 0){
            Minutes = 60 ;
            Hours = Hours -1 ;
        }
        
        if (Minutes <0){
            Minutes = Minutes * -1;
        }
        if (Hours <0){
            Hours = Hours * -1;
        }
        
        
        System.out.println(Hours+" Hours "+ Minutes +" Minutes");
        
input1.close();
    }
}
