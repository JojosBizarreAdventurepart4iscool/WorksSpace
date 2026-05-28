package BlackJack;

public class card {
    private int value = 0;
    private String s;

    public card(int v, String str) {
        value = v;
        s = str;
    }

    public int getvalue() {
        return value;
    }

    public String toString() {
        return s;
    }
}
