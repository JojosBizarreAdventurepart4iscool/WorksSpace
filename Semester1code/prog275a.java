import java.util.Scanner;

public class prog275a {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of points: ");
        System.out.print(input.nextInt());
        int target = input.nextInt();
        calc(target);
    }
    public static int calc(int t){
        for(int td = 0; td < (t/7); td++){
            for(int btd = 0; btd < (t/6); btd++){
                for(int fg = 0; fg <(t/3); fg++){
                    for(int s =0; s <(t/2); s++){
                    }
                }
            }
        }
        return t;
    }
}
