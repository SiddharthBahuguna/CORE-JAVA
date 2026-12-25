public class Pattern56{
   public static void main(String args[]){
      for(int i=1;i<=5;i++){
      int num;
      
      if(i<=3){
               num = 2*i-1;
              }
       else{
            num=11-2*i;
            }
        for(int j=1;j<=num;j++){
            System.out.print(num+" ");
            }
            System.out.println();
        }
   }
}