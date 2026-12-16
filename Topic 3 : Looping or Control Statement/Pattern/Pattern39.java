public class Pattern39{
     public static void main(String args[]){
        for(int i=1;i<=5;i++){
           for(int j=1;j<=9;j++){
              if(j==1 || j==9 || i==j || i+j==10){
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