import java.util.Scanner;

public class prog335b {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int target = input.nextInt();
        for (int x = 2; x < target; x++) {
            while(target%x == 0){
                System.out.print(x + " x" + " ");
                target = target/x;
            }
            input.close();
        }
    }
}
