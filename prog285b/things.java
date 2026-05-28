package prog285b;

public class things {
    private int number = 0;
    private int code = 0;
    private double sales = 0;
    private double temp = 0;
    private double temp2 = 0;
    private double commission = 0;

    public things(int n, int c, double s) {
        number = n;
        code = c;
        sales = s;
    }

    public void calc() {
        if (code == 8 || code == 5) {
            if (sales <= 5000) {
                commission = (sales * 0.075);
            } else {
                temp = 5000 * 0.075;
                sales = sales - 5000;
                temp2 = sales * 0.085;
                commission = temp + temp2;

            }
        } else if (code == 17) {
            if (sales <= 3500) {
                commission = (sales * 0.095);
            } else {
                temp = 3500 * 0.095;
                sales = sales - 3500;
                temp2 = sales * 0.12;
                commission = temp + temp2;
            }
        } else {
            commission = 0;
        }
    }

    public double getcomm() {
        return commission;
    }
}
