public class Pattern62 {

    public static void main(String[] args) {

        int n = 5;
        // Maximum number in the middle row

        // Outer loop controls 9 rows
        for (int i = 1; i <= 9; i++) {

            int rowNum;

            // Find how many numbers this row should contain
            if (i <= 5) {
                rowNum = i;
                // i = 1 → rowNum = 1
                // i = 2 → rowNum = 2
                // i = 3 → rowNum = 3
                // i = 4 → rowNum = 4
                // i = 5 → rowNum = 5
            }
            else {
                rowNum = 10 - i;
                // i = 6 → rowNum = 4
                // i = 7 → rowNum = 3
                // i = 8 → rowNum = 2
                // i = 9 → rowNum = 1
            }

            // Inner loop controls 9 columns
            for (int j = 1; j <= 9; j++) {

                // Find the starting column
                int start = 6 - rowNum;

                // Find the ending column
                int end = 4 + rowNum;

                // Check whether this column contains a number
                if (j >= start && j <= end && (j - start) % 2 == 0) {

                    // Calculate the number to print
                    int num = (j - start) / 2 + 1;

                    System.out.print(num + " ");
                }
                else {

                    // Print spaces for empty positions
                    System.out.print("  ");
                }
            }

            // Move to next row
            System.out.println();
        }
    }
}