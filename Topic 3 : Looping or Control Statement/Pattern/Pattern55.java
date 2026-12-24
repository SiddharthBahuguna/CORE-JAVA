public class Pattern55{
   public static void main(String args[]){
        for(int i=1;i<=5;i++){
            int num=0;
            for(int j=1;j<=9;j++){
                if(j>=6-i && j<=4+i){
                   if(j==6-i){
                             num=i;
                             }
                   else if(j<=5){
                             num++;
                            }
                   else{
                        num--;
                        }
                 System.out.print(num+" ");
                }
             else{
               System.out.print("  ");
              }
         }
      System.out.println();
    }
  }
}