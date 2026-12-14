public class Pattern36{
   public static void main(String args[]){
       for(int i=1;i<=11;i++){
          for(int j=1;j<=9;j++){
             if(i<=5){
                  if(j>=(6-i) && j<=(5+i-1)){
                     System.out.print("* ");
                     }
                   else{
                     System.out.print("  ");
                     }
                   }
              else{
                   if(j>=4 && j<=6){
                       System.out.print("* ");
                       }
                   else{
                        System.out.print("  ");
                       }
                    }
                 }
                 System.out.println();
                }
         }
}    