import java.util.Scanner;

public class grades {

    public static void main(String[] arg) {
        Scanner Grade = new Scanner(System.in);

        System.out.print("What's Your Grade?");
        int Gradenumber = Grade.nextInt();

        if (Gradenumber >= 90) {
            System.out.println("You got an A");
        } else if (Gradenumber >= 80) {
            System.out.println("You got a B");
        } else if (Gradenumber >= 70) {
            System.out.println("You got a C");
        } else if (Gradenumber >= 60) {
            System.out.println("You got a D");
        } else {
            System.out.println("You got a F");
        }
        Grade.close();
    }
}
