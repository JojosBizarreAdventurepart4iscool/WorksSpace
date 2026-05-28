import java.io.File;
import java.util.Scanner;

public class hangman {
    public static void main(String[] arg) {
        try {
            try (Scanner word = new Scanner(new File("hangman.txt"))) {
                Scanner letter = new Scanner(System.in);
                int random = (int) (Math.random() * 100);
                int cnt = 0;
                int attempts = 5;
                String answer = "";

                while (word.hasNext()) {
                    String temp = word.next();
                    if (cnt == random) {
                        answer = temp;
                    }
                    cnt++;
                }

                System.out.println(answer);
                String hidden = "";
                int length = answer.length();
                for (int x = 0; x < length; x++) {
                    hidden += "_";
                }
                System.out.print(hidden);
                System.out.println(" ");
                System.out.println(" ");
                System.out.println("The word is " + length + " letters long.");

                while (attempts >= 1) {
                    System.out.println("Guess a letter: ");
                    String guess = letter.next();
                    int guesslength = guess.length();
                    if (guesslength > 1) {
                        System.out.println("Only enter one letter.");
                    }
                    else {
                        if (answer.indexOf(guess) == -1) {
                            attempts -= 1;
                            System.out.println(guess + " is not in the word");
                            System.out.println("You have " + attempts + " extra attempt(s) left");
                        } else {
                            String temp = answer;
                            int l = 1;
                            while (temp.indexOf(guess) > -1) {
                                l += temp.indexOf(guess);
                                String front = hidden.substring(0, l - 1);
                                String back = hidden.substring(l);
                                temp = temp.substring(temp.indexOf(guess) + 1);
                                hidden = front + guess + back;
                                l += 1;
                            }
                            System.out.println(hidden);
                        }
                    }
                    if (attempts <= 0) {
                        System.out.println("No more attempts left");
                        System.out.println("");
                        System.out.println("The word was " + answer);
                        System.out.println("");
                        break;
                    }
                    if (hidden.equals(answer)) {
                        System.out.println("");
                        System.out.println("Congrts, You Won!");
                        System.out.println("");
                        break;
                    }
                }
                letter.close();
            }

        } catch (Exception e) {
            System.out.println("no file found");
        }

    }     
     
}
