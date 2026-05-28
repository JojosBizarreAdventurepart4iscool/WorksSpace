package Prog477a;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class prog477a {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("Prog477a/prog477a.txt"));
            int[][] a = new int[5][3];
            int mcnt = 0;
            int fcnt = 0;
            ArrayList<sort> list = new ArrayList<>();
            while (input.hasNext()) {
                int Gender = input.nextInt();
                int Grade = input.nextInt();
                sort something = new sort(Gender, Grade);
                list.add(something);
            }
            System.out.println("Grade   Male     Female    Total");
            for (int x = 0; x < 5; x++) {
                for (int y = 0; y < 3; y++) {
                    a[x][y] = 0;
                }
            }
            for (int x = 0; x < list.size(); x++) {
                sort s = list.get(x);
                a[s.getgrade() - 1][s.getgender() - 1]++;
                a[s.getgrade() - 1][2]++;

            }
            for (int x = 0; x < 5; x++) {
                for (int y = 0; y < 3; y++) {
                    if (x == 0){
                        System.out.print("A");
                    }
                    if (x == 1) {
                        System.out.print("B");
                    }
                    if (x == 2) {
                        System.out.print("C");
                    }
                    if (x == 3) {
                        System.out.print("D");
                    }
                    if (x == 4) {
                        System.out.print("F");
                    }

                    System.out.print("        " + a[x][y]);
                }
                System.out.println();
            }
            mcnt = a[0][0] + a[1][0] + a[2][0] + a[3][0] + a[4][0];
            fcnt = a[0][1] + a[1][1] + a[2][1] + a[3][1] + a[4][1];

            System.out.println("_______________________________________");
            System.out.println("total   " + mcnt + "         " + fcnt + "        " + (mcnt + fcnt));

        } catch (Exception e) {
            System.out.println("No file Found");
        }
    }
}
