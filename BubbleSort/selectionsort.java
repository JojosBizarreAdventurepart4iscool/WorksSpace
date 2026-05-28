package BubbleSort;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class selectionsort {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("BubbleSort/sort.txt"));
            ArrayList<Integer> something = new ArrayList<>();
            while (input.hasNextInt()) {
                something.add(input.nextInt());
            }
            for (int x = 0; x < something.size(); x++) {
                int min = something.get(x);
                int index = x;
                for (int y = x; y < something.size(); y++) {
                    if(min > something.get(y)){
                        min = something.get(y);
                        index = y;
                    }
                }
                 int temp = something.get(x);
                something.set(x,min);
                something.set(index,temp);
            }
            System.out.println(something);


        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
