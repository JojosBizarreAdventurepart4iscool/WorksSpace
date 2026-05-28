
public class prog335c {
    public static void main(String[] args) {
        System.out.println("A         B          C               A and not B OR B and not C");
        System.out.println("");
        System.out.println("");
        String yup = "";
        String yes = "";
        String yeah = "";
        String sure = "";
        for (int a = 0; a < 2; a++) {
            if (a == 0) {
              yup = "F";
            }
            if (a == 1) {
                 yup = "T";
            }
            for (int b = 0; b < 2; b++) {
                if (b == 0) {
                     yes = "F";
                }
                if (b == 1) {
                     yes = "T";
                }
                for (int c = 0; c < 2; c++) {
                    if (c == 0) {
                         yeah = "F";
                    }
                    if (c == 1) {
                         yeah = "T";
                    }

                    if (a == 1 && b != 1 || b==1 && c != 1){
                        sure = "T";
                    }
                    else {
                        sure = "F";
                    }


                    System.out.println(yup + "        " + yes + "         " + yeah + "                       " + sure);
                }
            }
        }
    }
}
