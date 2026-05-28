
package prog480a;

import java.util.ArrayList;

public class prog480a {
    public static void main(String[] args) {
        ArrayList<Day> days = new ArrayList<>();
        for (int x = 0; x > 6; x++) {
            Day oneday = new Day((int) (Math.random() * 10001 + 10000));
            oneday.calc();
            days.add(oneday);
        }
        System.out.println("Monday    " + days.get(0).getpro() + days.get(0).getsale() + days.get(0).getfixed()
                + days.get(0).getmat() + days.get(0).getlabor() + days.get(0).getaverage());
        System.out.println("Tuesday    " + days.get(1).getpro() + days.get(1).getsale() + days.get(1).getfixed()
                + days.get(1).getmat() + days.get(1).getlabor() + days.get(1).getaverage());
        System.out.println("Wendsday    " + days.get(2).getpro() + days.get(2).getsale() + days.get(2).getfixed()
                + days.get(2).getmat() + days.get(2).getlabor() + days.get(2).getaverage());
        System.out.println("Thurday    " + days.get(3).getpro() + days.get(3).getsale() + days.get(3).getfixed()
                + days.get(3).getmat() + days.get(3).getlabor() + days.get(3).getaverage());
        System.out.println("Friday    " + days.get(4).getpro() + days.get(4).getsale() + days.get(4).getfixed()
                + days.get(4).getmat() + days.get(4).getlabor() + days.get(4).getaverage());
        System.out.println("Saturday    " + days.get(5).getpro() + days.get(5).getsale() + days.get(5).getfixed()
                + days.get(5).getmat() + days.get(5).getlabor() + days.get(5).getaverage());
        int proT = 0;
        int saleT = 0;
        int fixT = 0;
        double matT = 0;
        double labT = 0;
        double avgT = 0;
        for(int x = 0; x <6; x++){
            proT += days.get(x).getpro();
            saleT += days.get(x).getsale();
            fixT += days.get(x).getfixed();
            matT += days.get(x).getmat();
            labT += days.get(x).getlabor();
        }
        avgT = (fixT + matT + labT)/saleT;
        System.out.println("Totals    " + proT+ "   " + saleT+ "   " + fixT+ "    " + matT+"   " + labT+ "   " + avgT);
    }
}