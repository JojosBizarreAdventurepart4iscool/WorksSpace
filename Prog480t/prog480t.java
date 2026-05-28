package Prog480t;

import java.util.Scanner;
import java.io.File;

public class prog480t {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("prog480t/prog480t.txt"));
            closest s1 = new closest(2,3);
            closest s2 = new closest(7,7);
            int cnt1 = 0;
            int cnt2 =0;
            while (input.hasNext()) {
                int row = input.nextInt();
                int colum = input.nextInt();
                int distance1 = Math.abs(row - s1.getx()) + Math.abs(colum - s1.gety());
                int distance2 = Math.abs(row - s2.getx()) + Math.abs(colum - s2.gety());
                if(distance1 < distance2){
                    System.out.println("Call location: " + row + " " + colum);
                    System.out.println("Station #1 responding");
                    System.out.println("Estimated arrival time: " + (distance1*0.5 + 2));
                    cnt1++;
                }
                if(distance1 > distance2){
                    System.out.println("Call location: " + row + " " + colum);
                    System.out.println("Station #2 responding");
                    System.out.println("Estimated arrival time: " + (distance2*0.5 + 2));
                    cnt2++;
                }
                System.out.println("");
            }
            System.out.println("Daily Report");
            System.out.println("Station      Responses");
            System.out.println("1             " + cnt1);
            System.out.println("2             "+ cnt2);
            System.out.println("Total Emergency calls for the day: " + (cnt1+cnt2));
            
            

        } catch (Exception e) {
            System.out.println("No file found");
        }
    }
}
