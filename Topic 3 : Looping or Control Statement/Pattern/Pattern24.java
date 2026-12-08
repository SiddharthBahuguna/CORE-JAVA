public class Pattern24 {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            int stars;
            if(i<=5){
               stars=i;
               }
            else{
               stars=10-i;
              }
          
            for (int j=1; j<= stars;j++) {

                if (j%2 == 1) {
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }
}

