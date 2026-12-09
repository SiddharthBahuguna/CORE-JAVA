public class Pattern29{
    public static void main(String args[]){
       for(int i=1;i<=9;i++){
         for(int j=1;j<=9;j++){
            if((i+j)%2==0 && (i+j)>=6 && (i-j)<=4 && (j-i)<=4 && (i+j)<=14){
              System.out.print("* ");
              }
            else{
               System.out.print("  ");
              }
            }
          System.out.println();
        }
     }
}