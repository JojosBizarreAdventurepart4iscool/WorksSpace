package BubbleSort;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class bubblesort {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(new File("BubbleSort/sort.txt"));
            ArrayList<Integer> something = new ArrayList<>();
            while(input.hasNextInt()){
                something.add(input.nextInt());
            }
            for(int x= 0; x < something.size(); x++){
                for (int y = 0; y < something.size()-1; y++) {
                    if(something.get(y) > something.get(y+1)){
                        int temp = something.get(y);
                        something.set(y,something.get(y+1));
                        something.set(y+1,temp);
                    }
                } System.out.println(something);
            }  

        } catch (Exception e) {
            System.out.println("No file found");
        }
    }
}
