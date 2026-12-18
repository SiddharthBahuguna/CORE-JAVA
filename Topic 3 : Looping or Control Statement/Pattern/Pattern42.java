public class Pattern42{
   public static void main(String args[]){
      for(int i=1;i<=5;i++){
         for(int j=1;j<=19;j++){
            if(((j>=6-i && j<=4+i) || (j>=16-i && j<=14+i)) && (i+j)%2==0){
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