import java.util.Scanner;

public class two048 {
    public static void main(String[] args) {
        Boolean gameover = false;
        Scanner input = new Scanner(System.in);
        int[][] board = new int[4][4];
        int ran1 = (int) (Math.random() * 10 + 1);
        if (ran1 == 1) {
            ran1 = 4;
        } else {
            ran1 = 2;
        }
        int ran2 = (int) (Math.random() * 10 + 1);
        if (ran2 == 1) {
            ran2 = 4;
        } else {
            ran2 = 2;
        }

        System.out.println("Starting #'s " + ran1 + " " + ran2);

        int posX = (int) (Math.random() * 4);
        int posY = (int) (Math.random() * 4);
        board[posX][posY] = ran1;
        System.out.println("");
        System.out.println("Positions (1) " + posX + " " + posY);

        // Use this//
        posX = (int) (Math.random() * 4);
        posY = (int) (Math.random() * 4);
        while (board[posX][posY] != 0) {
            posX = (int) (Math.random() * 4);
            posY = (int) (Math.random() * 4);

        }
        board[posX][posY] = ran2;
        System.out.println("");
        System.out.println("Positions (2) " + posX + " " + posY);

        while (gameover == false) {
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[0].length; c++) {
                    System.out.print(board[r][c] + "   ");
                }
                System.out.println("");
            }
            System.out.println("");
            System.out.println("Choose Direction: (W = Up; A = Left; S = Down; D = Right;)");
            String direction = input.next();
            if (direction.equals("W") || direction.equals("w")) {
                for (int t = 0; t < 3; t++) {
                    for (int r = 0; r < 3; r++) {
                        for (int y = 0; y < 4; y++) {
                            if (board[r][y] == 0) {
                                if (board[r + 1][y] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r + 1][y];
                                    board[r + 1][y] = temp;
                                }
                            }
                        }
                    }
                }
                for (int r = 0; r < 3; r++) {
                    for (int y = 0; y < 4; y++) {
                        if (board[r][y] == board[r + 1][y]) {
                            board[r][y] = board[r][y] + board[r + 1][y];
                            board[r + 1][y] = 0;
                        }
                    }
                }

                for (int t = 0; t < 3; t++) {
                    for (int r = 0; r < 3; r++) {
                        for (int y = 0; y < 4; y++) {
                            if (board[r][y] == 0) {
                                if (board[r + 1][y] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r + 1][y];
                                    board[r + 1][y] = temp;
                                }
                            }
                        }
                    }
                }
                posX = (int) (Math.random() * 4);
                posY = (int) (Math.random() * 4);
                while (board[posX][posY] != 0) {
                    posX = (int) (Math.random() * 4);
                    posY = (int) (Math.random() * 4);

                }
                board[posX][posY] = ran2;
                System.out.println("");
                System.out.println("Positions (2) " + posX + " " + posY);
            }

            if (direction.equals("S") || direction.equals("s")) {
                for (int t = 0; t < 3; t++) {
                    for (int r = 3; r > 0; r--) {
                        for (int y = 3; y >= 0; y--) {
                            if (board[r][y] == 0) {
                                if (board[r - 1][y] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r - 1][y];
                                    board[r - 1][y] = temp;
                                }
                            }
                        }
                    }
                }
                for (int r = 3; r > 0; r--) {
                    for (int y = 3; y >= 0; y--) {
                        if (board[r][y] == board[r - 1][y]) {
                            board[r][y] = board[r][y] + board[r - 1][y];
                            board[r - 1][y] = 0;
                        }
                    }
                }
                for (int t = 0; t < 3; t++) {
                    for (int r = 3; r > 0; r--) {
                        for (int y = 3; y >= 0; y--) {
                            if (board[r][y] == 0) {
                                if (board[r - 1][y] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r - 1][y];
                                    board[r - 1][y] = temp;
                                }
                            }
                        }
                    }
                }
                posX = (int) (Math.random() * 4);
                posY = (int) (Math.random() * 4);
                while (board[posX][posY] != 0) {
                    posX = (int) (Math.random() * 4);
                    posY = (int) (Math.random() * 4);

                }
                board[posX][posY] = ran2;
                System.out.println("");
                System.out.println("Positions (2) " + posX + " " + posY);
            }
            if (direction.equals("D") || direction.equals("d")) {
                for (int t = 0; t < 3; t++) {
                    for (int r = 0; r <= 3; r++) {
                        for (int y = 1; y <= 3; y++) {
                            if (board[r][y] == 0) {
                                if (board[r][y - 1] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r][y - 1];
                                    board[r][y - 1] = temp;
                                }
                            }
                        }
                    }
                }
                for (int r = 0; r <= 3; r++) {
                    for (int y = 1; y <= 3; y++) {
                        if (board[r][y] == board[r][y - 1]) {
                            board[r][y] = board[r][y] + board[r][y - 1];
                            board[r][y - 1] = 0;
                        }
                    }
                }
                for (int r = 0; r <= 3; r++) {
                    for (int y = 1; y <= 3; y++) {
                        if (board[r][y] == 0) {
                            if (board[r][y - 1] > 0) {
                                int temp = board[r][y];
                                board[r][y] = board[r][y - 1];
                                board[r][y - 1] = temp;
                            }
                        }
                    }
                }
                posX = (int) (Math.random() * 4);
                posY = (int) (Math.random() * 4);
                while (board[posX][posY] != 0) {
                    posX = (int) (Math.random() * 4);
                    posY = (int) (Math.random() * 4);

                }
                board[posX][posY] = ran2;
                System.out.println("");
                System.out.println("Positions (2) " + posX + " " + posY);
            }

            if (direction.equals("A") || direction.equals("a")) {
                for (int t = 0; t < 3; t++) {
                    for (int r = 0; r <= 3; r++) {
                        for (int y = 2; y <= 3; y++) {
                            if (board[r][y] == 0) {
                                if (board[r][y - 1] > 0) {
                                    int temp = board[r][y];
                                    board[r][y] = board[r][y - 1];
                                    board[r][y - 1] = temp;
                                }
                            }
                        }
                    }
                }
            }
            
        }
    }
}
