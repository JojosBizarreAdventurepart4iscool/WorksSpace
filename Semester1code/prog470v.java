import java.util.Scanner;

public class prog470v {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.println("Choose card size (1-5)");
        int size = input.nextInt();
        System.out.println("");
        System.out.println("");
        int[][] a = new int[size][size];
        int temp = 0;
        for (int x = 0; x < a.length; x++) {
            for (int y = 0; y < a.length; y++) {
                temp = temp + 1;
                a[x][y] = temp;
                System.out.print(a[x][y] + " ");
            }
            System.out.println("");
        }

        int[] b = new int[size];
        for (int x = 0; x < size; x++) {
            int randomnum = (int) (Math.random() * (size * size) + 1);
            b[x] = randomnum;
        }
        for (int y = 0; y < b.length; y++) {
            for (int x = 0; x < b.length - 1; x++) {
                if (b[x] > b[x + 1]) {
                    int t = b[x + 1];
                    b[x + 1] = b[x];
                    b[x] = t;
                }
            }
        }
        System.out.println("");
        System.out.println("");
        System.out.print("Numbers are: ");

        for (int x = 0; x < size; x++) {
            System.out.print(b[x] + "   ");
        }

        int cnt = 0;
        for (int x = 0; x < a.length; x++) {
            if (b[x] == a[x][x]) {
                cnt++;
            }
        }
        int cnt4 = 0;
        for (int x = 0; x < a.length; x++) {
            if (b[x] == a[x][size - x-1]) {
                cnt4++;
            }
        }

        int cnt2 = 0;

        for (int y = 0; y < a.length; y++) {
            for (int x = 0; x < a.length; x++) {
                if (b[x] == a[x][y]) {
                    cnt2++;
                }
            }
            if (cnt2 == a.length) {
                break;
            }
        }

        int cnt3 = 0;
        for (int x = 0; x < a.length; x++) {
            for (int y = 0; y < a.length; y++) {
                if (b[y] == a[x][y]) {
                    cnt3++;
                }
            }
            if (cnt3 == a.length) {
                break;
            }
        }

        if (cnt == a.length) {
            System.out.println("You're a diagonal winner!");
        } else if (cnt4 == a.length) {
            System.out.println("You're a diagonal winner!");
        } else if (cnt2 == a.length) {
            System.out.println("You're a Column winner!");
        } else if (cnt3 == a.length) {
            System.out.println("You're a Row winner!");
        } else {
            System.out.println("You're not a winner");
        }
        input.close();
    }
}
