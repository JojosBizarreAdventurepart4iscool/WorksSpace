public class prog335a {
    public static void main(String[] arg) {
        int x = (int) (Math.random() * 24 + 1);
        System.out.println(x);
        int y = (int) (Math.random() * 24 + 1);
        System.out.println(y);
        int z = (int) (Math.random() * 24 + 1);
        System.out.println(z);

        int smallest = x;
        if (y < smallest) {
            smallest = y;
        }
        if (z < smallest) {
            smallest = z;
        }
        int highest = x;
        if (y > highest) {
            highest = y;
        }
        if (z > highest) {
            highest = z;
        }
        int middle = x;
        if (x > smallest && x < highest) {
            middle = x;
        }
        if (y > smallest && y < highest) {
            middle = y;
        }
        if (z > smallest && z < highest) {
            middle = z;
        }

        int answer = smallest * (middle + highest);
        
        System.out.println("The smallest times the sum of the other two numbers is " + answer);
    }
}
