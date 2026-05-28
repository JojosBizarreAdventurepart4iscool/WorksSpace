import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
public class prog260a2 {
    public static void main(String[] args){
        try{
            Scanner s = new Scanner(new File("prog260a.txt"));
            ArrayList<Student> list = new ArrayList<>();
            while(s.hasNext()){
                int c = s.nextInt();
                int g = s.nextInt();
                int sex = s.nextInt();
                Student gary = new Student(c, g, sex);
                list.add(gary);
            }
            int soph = 0;
            int jun = 0;
            int sen = 0;
            for (int x = 0; x < list.size(); x++){
                Student g = list.get(x);
                int cl = g.getCla();
                if(cl == 10){
                    soph++;
                } else if(cl == 11){
                    jun++;
                }
                else{
                    sen++;
                }
            }
            System.out.println("class         Number");
            System.out.println("10             " + soph);
            System.out.println("11             " + jun);
            System.out.println("12             " + sen);
        } catch (Exception e){
            System.out.println(e);
        }
    }
}
