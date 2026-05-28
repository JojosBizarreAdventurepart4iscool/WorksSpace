

public class prog230u {
    public static void main(String[] args) {
        System.out.println("2 is a divisor of " + loop());
        System.out.println("3 is a divisor of " + loop() + " + 1");
        System.out.println("4 is a divisor of " + loop() + " + 2");
        System.out.println("5 is a divisor of " + loop() + " + 3");
        System.out.println("6 is a divisor of " + loop() + " + 4");
        System.out.println("7 is a divisor of " + loop() + " + 5");
        System.out.println("8 is a divisor of " + loop() + " + 6");
        System.out.println("9 is a divisor of " + loop() + " + 7");
        System.out.println("10 is a divisor of " + loop() + " + 8");
    }
    public static int loop() {
        int n = 3;
        while (true) {
            if (n % 2 == 0 && (n + 1) % 3 == 0 && (n + 2) % 4 == 0 && (n + 3) % 5 == 0 && (n + 4) % 6 == 0
                    && (n + 5) % 7 == 0 && (n + 6) % 8 == 0 && (n + 7) % 9 == 0 && (n + 8) % 10 == 0) {
                return n;
            }
            n++;
        }
    }
}

