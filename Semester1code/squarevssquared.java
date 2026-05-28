public class squarevssquared {
    public static void main(String[] arg) {
        for (int x = 1; x <= 50; x++) {

            double square = Math.pow(x, 2);
            double squareroot = Math.sqrt(x);

            squareroot = (double) ((int) squareroot * 100 + 0.5) / 100;

            System.out.print(x + " ");
            System.out.print(square + " ");
            System.out.println(squareroot + " ");

        }

    }
}
