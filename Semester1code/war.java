import java.util.ArrayList;
import java.util.Scanner;

public class war {
    public static void main(String[] args) {
        int score1 = 0;
        int score2 = 0;
        int twar = 0;
        Scanner input1 = new Scanner(System.in);
        System.out.println("How many games?");
        int rounds = input1.nextInt();
        for (int x = 0; x < rounds; x++) {
            ArrayList<Integer> arr1 = newdeck();
            arr1 = shuffle(arr1);
            ArrayList<Integer> arr2 = new ArrayList<>();

            while (arr1.size() > 26) {
                int spot = (int) (Math.random() * arr1.size());
                arr2.add(arr1.get(spot));
                arr1.remove(spot);
            }
            System.out.println(arr1);
            System.out.println(arr2);

            while (rounds != x) {
                twar = play(arr1, arr2, score1, score2, twar);
                if (arr1.size() == 0 && arr2.size() > 0) {
                    score2++;
                    System.out.println("P1 Has run out of cards. P2 won");
                    System.out.println("P1 wins: " + score1);
                    System.out.println("P2 wins: " + score2);
                    System.out.println("triple war conditions: " + twar);

                } else if (arr2.size() == 0 && arr1.size() > 0) {
                    score1++;
                    System.out.println("P2 Has run out of cards. P1 won");
                    System.out.println("P1 wins: " + score1);
                    System.out.println("P2 wins: " + score2);
                    System.out.println("triple war conditions: " + twar);
                } else if (arr1.get(0) == arr2.get(0)) {
                    if (arr1.size() < 2) {
                        score2++;
                        System.out.println("P1 wins: " + score1);
                        System.out.println("P2 wins: " + score2);
                        System.out.println("triple war conditions: " + twar);
                    } else if (arr2.size() < 2) {
                        score1++;
                        System.out.println("P2 not enough cards for war. P1 wins");
                        System.out.println("P1 wins: " + score1);
                        System.out.println("P2 wins: " + score2);
                        System.out.println("triple war conditions: " + twar);

                    } else if (arr1.get(1) == arr2.get(1) || arr1.get(2) == arr2.get(2)) {
                        if (arr1.size() < 5) {
                            score2++;
                            System.out.println("P1 not enough cards for double war. P2 wins");
                            System.out.println("P1 wins: " + score1);
                            System.out.println("P2 wins: " + score2);
                            System.out.println("triple war conditions: " + twar);

                        } else if (arr2.size() < 5) {
                            score1++;
                            System.out.println("P2 not enough cards for double war. P1 wins");
                            System.out.println("P1 wins: " + score1);
                            System.out.println("P2 wins: " + score2);
                            System.out.println("triple war conditions: " + twar);

                        } else if (arr1.get(3) == arr2.get(3) || arr1.get(4) == arr2.get(4)) {
                            twar++;
                            System.out.println("Tripe War active. Tie.");
                            System.out.println("P1 wins: " + score1);
                            System.out.println("P2 wins: " + score2);
                            System.out.println("triple war conditions: " + twar);

                        }
                    }
                }
                arr1.clear();
                arr2.clear();

            }
        }
        input1.close();
    }

    public static ArrayList<Integer> newdeck() {
        ArrayList<Integer> deck = new ArrayList<>();
        for (int x = 1; x < 14; x++) {
            deck.add(x);
            deck.add(x);
            deck.add(x);
            deck.add(x);
        }
        return deck;
    }

    public static ArrayList<Integer> shuffle(ArrayList<Integer> arr1) {
        ArrayList<Integer> PlayingDeck = new ArrayList<>();
        while (arr1.size() > 0) {
            int spot = (int) (Math.random() * arr1.size());
            PlayingDeck.add(arr1.get(spot));
            arr1.remove(spot);
        }
        return PlayingDeck;
    }

    public static int play(ArrayList<Integer> arr1, ArrayList<Integer> arr2, int score1, int score2, int twar) {
        int temp = 0;
        while (arr1.size() > 0 && arr2.size() > 0) {

            if (arr1.get(0) == 1 && arr2.get(0) != 1) {

                temp = arr2.get(0);
                arr1.add(temp);
                arr2.remove(0);
                arr1.add(arr1.get(0));
                arr1.remove(0);
            } else if (arr2.get(0) == 1 && arr1.get(0) != 1) {

                temp = arr1.get(0);
                arr2.add(temp);
                arr1.remove(0);
                arr2.add(arr2.get(0));
                arr2.remove(0);
            } else if (arr1.get(0) > arr2.get(0)) {

                temp = arr2.get(0);
                arr1.add(temp);
                arr2.remove(0);
                arr1.add(arr1.get(0));
                arr1.remove(0);
            } else if (arr2.get(0) > arr1.get(0)) {

                temp = arr1.get(0);
                arr2.add(temp);
                arr1.remove(0);
                arr2.add(arr2.get(0));
                arr2.remove(0);

            } else if (arr1.get(0) == arr2.get(0)) {
                if (arr1.size() < 2) {
                    break;
                } else if (arr2.size() < 2) {
                   break;
                } else if (arr1.get(1) > arr2.get(1) && arr1.get(2) > arr2.get(2)) {

                    arr1.add(arr2.get(0));
                    arr1.add(arr2.get(1));
                    arr1.add(arr2.get(2));
                    arr2.remove(0);
                    arr2.remove(0);
                    arr2.remove(0);
                    arr1.add(arr1.get(0));
                    arr1.add(arr1.get(1));
                    arr1.add(arr1.get(2));
                    arr1.remove(0);
                    arr1.remove(0);
                    arr1.remove(0);
                } else if (arr2.get(1) > arr1.get(1) || arr2.get(2) > arr1.get(2)) {

                    arr2.add(arr1.get(0));
                    arr2.add(arr1.get(1));
                    arr2.add(arr1.get(2));
                    arr1.remove(0);
                    arr1.remove(0);
                    arr1.remove(0);
                    arr2.add(arr2.get(0));
                    arr2.add(arr2.get(1));
                    arr2.add(arr2.get(2));
                    arr2.remove(0);
                    arr2.remove(0);
                    arr2.remove(0);

                } else if (arr1.get(1) == arr2.get(1) || arr1.get(2) == arr2.get(2)) {
                    if (arr1.size() < 5) {
                      break;
                    } else if (arr2.size() < 5) {
                      break;
                    } else if (arr1.get(3) > arr2.get(3) || arr1.get(4) > arr2.get(4)) {
                        arr1.add(arr2.get(0));
                        arr1.add(arr2.get(1));
                        arr1.add(arr2.get(2));
                        arr1.add(arr2.get(3));
                        arr1.add(arr2.get(4));
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);
                        arr1.add(arr1.get(0));
                        arr1.add(arr1.get(1));
                        arr1.add(arr1.get(2));
                        arr1.add(arr1.get(3));
                        arr1.add(arr1.get(4));
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                    } else if (arr1.get(3) < arr2.get(3) || arr1.get(4) < arr2.get(4)) {
                        arr2.add(arr1.get(0));
                        arr2.add(arr1.get(1));
                        arr2.add(arr1.get(2));
                        arr2.add(arr1.get(3));
                        arr2.add(arr1.get(4));
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                        arr1.remove(0);
                        arr2.add(arr2.get(0));
                        arr2.add(arr2.get(1));
                        arr2.add(arr2.get(2));
                        arr2.add(arr2.get(3));
                        arr2.add(arr2.get(4));
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);
                        arr2.remove(0);

                    }
                }
            } else if (arr1.get(3) == arr2.get(3) || arr1.get(4) == arr2.get(4)) {
                break;
            }

            System.out.println(arr1);
            System.out.println(arr2);
        }
        return twar;

    }
}