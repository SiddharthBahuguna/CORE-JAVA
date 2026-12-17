public class Pattern41{
    public static void main(String args[]){
        for(int i=1;i<=11;i++){
            for(int j=1;j<=11;j++){
               if(i==6 || i==j || i+j==12 || j==6){
                   System.out.print("*");
                   }
               else{
                  System.out.print(" ");
                  }
                }
             System.out.println();
           }
       }
 }