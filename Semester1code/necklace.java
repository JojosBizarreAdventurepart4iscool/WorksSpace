import java.util.Scanner;

public class necklace {
    public static void main(String[] arg) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First starting number:");
        int num1 = input.nextInt();
        System.out.print("Enter Second starting Number:");
        int cnt = 2;
        int num2 = input.nextInt();
        int num3 = num1;
        int num4 = num2;
        System.out.print(num1+ " ");
        System.out.print(num2 + " ");
        

        num3 = (num3 + num4)%10;
        System.out.print(num3+" ");
        num4 = (num4 + num3)%10;
        System.out.print(num4+" ");
        while(num3 != num1 || num4 != num2) {
            num3 = (num3 + num4)%10;
            cnt++;
            System.out.print(num3+" ");
            if(num3 ==num2 && num4 ==num1){
                break;
            }
            num4 = (num4 + num3)%10;
            System.out.print(num4+" ");
            cnt ++;
        }

        System.out.println("Number of steps: " + cnt);

        input.close();
        
    }
}
