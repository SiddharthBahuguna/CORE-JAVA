public class Pattern35{
    public static void main(String args[]){
        for(int i=1;i<=9;i++){
           for(int j=1;j<=9;j++){
              if((i+j)==6 || (i-j)==4 || (i+j)==14 || (j-i)==4 || (j==5 && (i==2 || i==8))){
                  System.out.print("# ");
                  }
               else{
                   System.out.print("  ");
                  }
                }
              System.out.println();
            }
      }
}