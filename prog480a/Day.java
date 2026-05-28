package prog480a;

public class Day {
    private int produced = 0;
    private int saleable = 0;
    private int fixed = 5500;
    private double material = 0;
    private double labor = 0;
    private double average = 0;

    public Day(int amount) {
      produced = amount;
     saleable =(int) (produced * (1-0.0275));
    }
    public void calc(){
      material = saleable * 0.85;
      labor = produced * 1.03;
      average = (fixed + material + labor)/saleable;
    }
    public int getpro(){
      return produced;
    }
    public int getsale(){
      return saleable;
    }
    public int getfixed(){
      return fixed;
    }
    public double getmat(){
      return material;
    }
    public double getlabor(){
      return labor;
    }
    public double getaverage(){
      return average;
    }
}
