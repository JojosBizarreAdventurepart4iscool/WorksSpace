package OtherCode;
import java.util.Scanner;

public class triple2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Type a word: ");
        String word = input.next();
        boolean yup = false;
        for (int x = 0; x < word.length()-3; x++) {
            String s = word.substring(x, x+1);
            s = s + s + s;
            if (s.equals(word.substring(x,x+3))) {
                yup = true;
            }
        }
        System.out.println(yup);
    }
}

// if (word.substring(0, 3).equals(word.substring(0, 1) + word.substring(0, 1) +
// word.substring(0, 1))) {
// System.out.println(word.substring(0, 3));