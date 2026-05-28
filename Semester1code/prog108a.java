import java.util.Scanner;
public class prog108a {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter seconds: ");
        int amount = input.nextInt(); 
        System.out.println();
        System.out.println(amount + " seconds equals " + minutes(amount) + " minutes and " + seconds(amount) + " seconds");
           input.close();
    }
 
    public static int minutes(int a){
        int m = a/60;
        return m;
    }
    public static int seconds(int a){
        int s = a % 60;
        return s;
    }
}
