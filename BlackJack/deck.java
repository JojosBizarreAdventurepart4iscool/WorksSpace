package BlackJack;

import java.util.ArrayList;

public class deck {
    private ArrayList<card> d;

    public deck(int amount) {
        d = new ArrayList<>();
        for (int x = 1; x <= 13; x++) {

            int value = x;
            String type = "";
            if (value == 11) {
                value = 10;
                type = "Jack of ";
            } else if (value == 12) {
                value = 10;
                type = "Queen of ";
            } else if (value == 13) {
                value = 10;
                type = "King of ";
            } else if (value == 1) {
                type = "Ace of ";
            } else {
                type = value + " of ";
            }

            card temp = new card(value, type + "Hearts");
            card temp2 = new card(value, type + "Diamonds");
            card temp3 = new card(value, type + "Spades");
            card temp4 = new card(value, type + "Clubs");
            d.add(temp);
            d.add(temp2);
            d.add(temp3);
            d.add(temp4);
        }
        d = shuffle(d);
    }
    public card draw(){
       card c = d.get(0);
       d.remove(0);
       return c;  
    }
    
    public static ArrayList<card> shuffle(ArrayList<card> arr1) {
        ArrayList<card> PlayingDeck = new ArrayList<>();
        while (arr1.size() > 0) {
            int spot = (int) (Math.random() * arr1.size());
            PlayingDeck.add(arr1.get(spot));
            arr1.remove(spot);
        }
        return PlayingDeck;
    }
}
