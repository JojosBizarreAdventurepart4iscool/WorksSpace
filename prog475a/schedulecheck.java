package prog475a;

import java.util.ArrayList;

public class schedulecheck {
    private int customer = 0;
    private int plan = 0;
    private int temp = 0;
    private ArrayList<Integer> num = new ArrayList<>();

    public schedulecheck(int c, int p) {
        customer = c;
        plan = p;
    }

    public int getcustomer() {
        return customer;
    }

    public int getplan() {
        return plan;
    }

    public ArrayList<Integer> create() {
        temp = plan;
        for (int x = 0; x < 5; x++) {
            num.add(0, temp % 10);
            temp = temp / 10;
        }
        return num;
    }

    public boolean check(String[][] checker) {
        int r = 0;
        int c = 0;
        boolean thing = true;
        for (int x = 0; x < 4; x++) {
            r = num.get(x);
            c = num.get(x + 1);
            if(r == 0 || c == 0){
                break;
            }
            System.out.print(r +"   " + c + "   " );
            if (checker[r-1][c-1].equals("N")) {
                thing = false;
                System.out.print("Unavailable");
                break;
            }
            else{
                System.out.print("Avaliable");
            }
            System.out.println();
        }
        return true;
    }

}
