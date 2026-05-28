public class cardshark {
    public static void main(String[] args) {
        int wincnt = 0;
        int lose = 0;

        for (int x = 0; x <= 10000; x++) {
            int y = (int) (Math.random() * 52 + 1);
            if (y <= 13) {
                wincnt++;
            } else {
                y = (int) (Math.random() * 52 + 1);
                if (y <= 13) {
                    wincnt++;
                } else {
                    lose++;
                }
            }
              
        }
        System.out.println("Number of Games: 10000" + " Wins: " + wincnt + " Loses: " + lose);
    }
}
