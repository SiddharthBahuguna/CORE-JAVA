public class Pattern14{
   public static void main(String args[]){
      for(int i=1;i<=7;i++){
         for(int j=1;j<=7;j++){
           if(j<=8-i){
             System.out.print("*");
             }
            else{
             System.out.print(" ");
            }
           }
          System.out.println();
        }
          for(int i2=1;i2<=6;i2++){
             for(int j2=1;j2<=7;j2++){
                if(j2<=i2+1){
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