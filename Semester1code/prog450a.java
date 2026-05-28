import java.util.Scanner;

public class prog450a {
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        int[] arr1 = new int[50];
        int[] arr2 = new int[50];
        System.out.println("Enter first number: ");
        String temp = input1.next();
        System.out.println("Enter second number: ");
        String temp2 = input1.next();
        // First Array
        for (int x = 0; x < temp.length(); x++) {
            String a = temp.substring(x, (x + 1));
            int v = Integer.parseInt(a);
            arr1[50 - temp.length() + x] = v;

        }
        for (int y = 0; y < (50 - temp.length()); y++) {
            arr1[y] = 0;
        }
        // Second Array
        for (int x = 0; x < temp2.length(); x++) {
            String a = temp2.substring(x, (x + 1));
            int v = Integer.parseInt(a);
            arr2[50 - temp2.length() + x] = v;
        }
        for (int y = 0; y < (50 - temp2.length()); y++) {
            arr2[y] = 0;
        }
        int extra = 0;
        for (int x = 49; x >= 0; x--) {
            int tempsum = arr1[x] + arr2[x] + extra;
            int sum = tempsum % 10;
            extra = tempsum / 10;
            arr1[x] = sum;

        }
        boolean check = false;
        for (int x = 0; x < arr1.length; x++) {
            if (arr1[x] > 0|| check==true){
            System.out.print(arr1[x]);
            check = true;

            }
        }
    }
}
