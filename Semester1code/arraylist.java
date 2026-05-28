import java.util.ArrayList;

public class arraylist {
    public static void main(String[] arg) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(1);
        System.out.println(arr);
        arr.add(10);
        arr.add(15);
        arr.add(1,16);
        System.out.println(arr);
        arr.set(2,11);
        System.out.println(arr.get(1));
        System.out.println(arr.size());
        System.out.println(arr);
        for(int x = 0; x < arr.size(); x++){
            System.out.println(arr.get(x));
        }
    }
}
