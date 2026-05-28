public class circle {
    public static void main(String[] arg) {
        double radius = 3.712;
        double area;
        double circumfrence;

        area = Math.PI * Math.pow(2,radius);
        circumfrence = (Math.PI * 2) * radius;

        area = (double) ((int)(area*100+0.5))/100;
        circumfrence = (double) ((int)(circumfrence*100+0.5))/100;

        System.out.println(area);
        System.out.println(circumfrence);








    }
}
