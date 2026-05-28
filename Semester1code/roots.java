public class roots {
    public static void main(String[] arg ) {
        int a = 1;
        int b = 1;
        int c = -2;

        double root1;
        double root2;

        root1 = (-b + Math.sqrt(Math.pow(2,b) - 4*a*c))/(2*a);
        root2 = (-b - Math.sqrt(Math.pow(2,b) - 4*a*c))/(2*a);

        System.out.println("The roots are: " +  root1 +  root2);
        



    }
    
}
