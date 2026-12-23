public class Pattern54{
   public static void main(String args[]){
        for(int i=1;i<=5;i++){
           int num=5;
           for(int j=5;j>=i;j--){
              if(j==1 || j==3 || j==5){
                System.out.print(6-i+" ");
                }
              else{
               System.out.print("* ");
              }
          }
      System.out.println();
     }
  }
}