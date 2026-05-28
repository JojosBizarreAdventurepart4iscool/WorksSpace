package BubbleSort;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class Binarysort {
    public static void main(String[] args) {
        try {
            Scanner file = new Scanner(new File("BubbleSort/sorted.txt"));
            Scanner input = new Scanner(System.in);
            int goal = 0;
            int lower = 0;
            int middle = 0;
            int highest = 0;
            int fcnt = 0;
            ArrayList<Integer> something = new ArrayList<>();
            while (file.hasNextInt()) {
                something.add(file.nextInt());
            }
            highest = something.size() - 1;
            middle = (highest + lower) / 2;
            System.out.println(something);
            System.out.println("Pick a number to find it's position & how many times it took to find it");
            goal = input.nextInt();
            while (something.get(middle) != goal) {
                if (middle == highest || middle == lower || goal < 2 || goal > 100) {
                    System.out.println("Number not found in file");
                    break;
                } else if (something.get(middle) < goal) {
                    lower = middle;
                    middle = (highest + lower) / 2;
                } else if (something.get(middle) > goal) {
                    highest = middle;
                    middle = (highest + lower) / 2;
                }

                fcnt++;
            }
            if (something.get(middle) == goal) {
                System.out.println("Your number is at position " + middle);
                System.out.println("it took " + fcnt + " attempts to find");
            }

        } catch (Exception e) {
            System.out.println("No file found");

        }
    }
}
