import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;

public class prog404a {
    public static void main(String[] arg) {
        try {
            Scanner input = new Scanner(new File("prg404a1.txt"));
            Scanner input2 = new Scanner(new File("prg404a2.txt"));
            ArrayList<Integer> arr1 = new ArrayList<>();
            ArrayList<Integer> arr2 = new ArrayList<>();
            ArrayList<Integer> arr3 = new ArrayList<>();
            ArrayList<Integer> arr4 = new ArrayList<>();
            while (input.hasNext()) {
                int num = input.nextInt();
                if (num >= 0) {
                    arr1.add(num);

                }
                if (num < 0) {
                    arr2.add(num);

                }
            }
            System.out.println("1st Array");
            for(int x = 0; x < arr1.size(); x++){
                System.out.println(arr1.get(x));
            }
            System.out.println("");
            System.out.println("2nd Array");
            for(int x = 0; x < arr2.size(); x++){
                System.out.println(arr2.get(x));
            }

            while (input2.hasNext()) {
                int num = input2.nextInt();
                if (num >= 0) {
                    arr3.add(num);

                }
                if (num < 0) {
                    arr4.add(num);

                }
            }
            System.out.println("");
            System.out.println("3rd Array");
            for(int x = 0; x < arr3.size(); x++){
                System.out.println(arr3.get(x));
            }
            System.out.println("");
            System.out.println("4th Array");
            for(int x = 0; x < arr4.size(); x++){
                System.out.println(arr4.get(x));
            }







        } catch (Exception e) {
            System.out.println("No file found.");
        }

    }
}
