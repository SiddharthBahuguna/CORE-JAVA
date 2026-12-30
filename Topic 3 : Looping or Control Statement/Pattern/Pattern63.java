public class Pattern63 {
    public static void main(String args[]) {

        for (int i = 1; i <= 7; i++) {

            int num;

            if (i <= 4) {
                num = i;
            }
            else {
                num = 8 - i;
            }

            for (int j = 1; j <= num; j++) {

                System.out.print(num);

                if (j < num) {
                    System.out.print(" * ");
                }
            }

            System.out.println();
        }
    }
}