package OtherCode;
import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = input.nextInt();
        for(int x = 0; x < n; x++){
            if(n==0){
                System.out.println();
            }
            if(n==1){
                System.out.println();
            }
            n = (n-1)+(n-2);
        }
    }
}