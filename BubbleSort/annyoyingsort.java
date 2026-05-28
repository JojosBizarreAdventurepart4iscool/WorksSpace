package BubbleSort;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class annyoyingsort {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("BubbleSort/sort.txt"));
            ArrayList<Integer> something = new ArrayList<>();
            while (input.hasNextInt()) {
                something.add(input.nextInt());
            }
            for(int x = 0; x < something.size(); x++){
                for(int y = 0; y < x ; y++){
                    if(something.get(x) < something.get(y)){
                        int num = something.get(x);
                        something.remove(x);
                        something.add(y,num);
                        break;
                    }

                }
            }
            System.out.println(something);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
