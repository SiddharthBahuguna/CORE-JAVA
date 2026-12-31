public class Pattern65{
    public static void main(String args[]){
         for (int i = 1; i <= 7; i++) { 
 
            // Inner loop controls 4 columns
            for (int j = 1; j <= 4; j++) { 
 
                int num; 
 
                // Find the number for the current row
                if (i <= 4) { 
                    num = i; 
                } 
                else { 
                    num = 8 - i; 
                } 
 
                // Check whether the current column should contain the number
                if (j >= 5 - num) { 
                    System.out.print(num + "   "); //3 spaces
                } 
                else { 
                    System.out.print("    "); // 4 spaces ,\t can also be used
                } 
            } 
 
            // Move to the next row
            System.out.println(); 
        } 
    } 
}