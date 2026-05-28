package BlackJack;

import java.util.Scanner;
import java.util.ArrayList;

public class BlackJack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String anwser = "";
        String loop = "";
        int cnt1 = 0;
        int cnt2 = 0;
        int money = 500;
        int bet = 0;
        boolean repeat = true;
        Scanner input2 = new Scanner(System.in);
        ArrayList<card> discard = new ArrayList<>();
        // Start
        deck d = new deck(52);
        ArrayList<card> player = new ArrayList<>();
        ArrayList<card> dealer = new ArrayList<>();
        while (repeat = true && money >= 50) {
            player.add(d.draw());
            player.add(d.draw());
            dealer.add(d.draw());
            dealer.add(d.draw());
            System.out.println("Your Wallet: $" + money);
            System.out.println();
            System.out.println("Minimum Bet is: $50/Maximum Bet is $500");
            System.out.println();
            System.out.print("Your bet: $");
            bet = input2.nextInt();
            if (bet >= 50 && bet <= 500) {
                money = money - bet;
                // Your Hand
                System.out.println("");
                System.out.println("Your Hand");
                for (int x = 0; x < player.size(); x++) {
                    if (player.get(x).getvalue() == 1 && cnt1 < 11) {
                        cnt1 += 11;
                        System.out.println(player.get(x));
                    } else {
                        cnt1 += player.get(x).getvalue();
                        System.out.println(player.get(x));
                    }
                }
                System.out.println("The value of your cards are: " + cnt1);
                System.out.println("Hit or stay?");
                anwser = input.next();
                // Hit or Stay Player
                boolean bust = false;
                while (cnt1 < 21) {
                    if (anwser.equals("Hit") || anwser.equals("hit")) {
                        cnt1 = 0;
                        player.add(d.draw());
                        System.out.println();
                        System.out.println("Your Hand");
                        boolean checkAce = false;
                        for (int x = 0; x < player.size(); x++) {
                            if (player.get(x).getvalue() == 1) {
                                checkAce = true;
                            }
                            cnt1 += player.get(x).getvalue();
                            System.out.println(player.get(x));
                        }
                        if (cnt1 < 12 && checkAce == true) {
                            cnt1 += 10;
                        }
                        System.out.println("The value of your cards are: " + cnt1);
                        if (cnt1 > 21) {
                            System.out.println("Bust! you lose");
                            System.out.println();
                            System.out.println("Dealer wins $" + (bet * 2));
                            System.out.println("Money in Wallet $" + money);
                            bust = true;
                        } else {
                            System.out.println("Hit or stay?");
                            anwser = input.next();
                        }
                    }
                    if (anwser.equals("Stay") || anwser.equals("stay")) {
                        System.out.println("Final Score for this round is: " + cnt1);
                        break;
                    }
                    // Hit or Stay Dealer
                }
                if (bust == true) {
                    System.out.println("");
                } else {
                    System.out.println();
                    System.out.println("Dealer Hand");
                    for (int x = 0; x < dealer.size(); x++) {
                        if (dealer.get(x).getvalue() == 1 && cnt2 < 11) {
                            cnt2 += 11;
                            System.out.println(dealer.get(x));
                        } else {
                            cnt2 += dealer.get(x).getvalue();
                            System.out.println(dealer.get(x));
                        }
                    }
                    System.out.println("The value of the dealers cards are: " + cnt2);
                    while (cnt2 < cnt1) {
                        cnt2 = 0;
                        dealer.add(d.draw());
                        System.out.println();
                        System.out.println("Dealer Hand");
                        for (int x = 0; x < dealer.size(); x++) {
                            if (dealer.get(x).getvalue() == 1 && cnt2 < 11) {
                                cnt2 += 11;
                                System.out.println(dealer.get(x));
                            } else {
                                cnt2 += dealer.get(x).getvalue();
                                System.out.println(dealer.get(x));
                            }
                        }
                        System.out.println("The value of the dealers cards are: " + cnt2);
                        if (cnt2 > 21) {
                            System.out.println("Bust! Dealer Loses");
                            System.out.println("");
                            System.out.println("You win");
                            System.out.println("Total Money Won: $" + (bet * 2));
                            money = bet * 2;
                            System.out.println("Money in Wallet $" + money);
                        }
                        // round analysis
                    }
                    if (cnt1 > cnt2 && cnt1 <= 21) {
                        System.out.println("Player wins this round");
                        System.out.println();
                        System.out.println("Total Money Won: $" + (bet * 2));
                        money = bet * 2;
                        System.out.println("Money in Wallet $" + money);
                    }
                    if (cnt2 > cnt1 && cnt2 <= 21 || bust == true) {
                        System.out.println("Dealer wins this round");
                        System.out.println();
                        System.out.println("Dealer wins $" + (bet * 2));
                        System.out.println("Money in Wallet $" + money);
                    }
                    if (cnt1 == cnt2) {
                        System.out.println("Tie!");
                        money = bet;
                        System.out.println("Money in Wallet $" + money);
                    }
                }
                System.out.println("Do you want to play again? (Yes or No)");
                loop = input.next();
                if (loop.equals("No") || loop.equals("no")) {
                    repeat = false;
                    break;
                }
                if (loop.equals("Yes") || loop.equals("yes")) {
                    if (money <= 50) {
                        System.out.println("Not enough money to bet");
                    }
                    cnt1 = 0;
                    cnt2 = 0;
                    for (int x = 0; x < player.size(); x++) {
                        discard.add(player.get(x));
                        discard.add(dealer.get(x));
                    }
                    player.clear();
                    dealer.clear();
                    repeat = true;
                }
            } else {
                System.out.println("Follow the rules");
                break;
            }
        }
    }
}