public class Pattern61{
    // Creates a class named Pattern60

    public static void main(String args[]) {
        // Main method: program execution starts from here

        // Outer loop controls the 9 rows
        for (int i = 1; i <= 9; i++) {
            // i = 1 → first row
            // i = 2 → second row
            // i = 3 → third row
            // i = 4 → fourth row
            // i = 5 → middle row
            // i = 6 → sixth row
            // ...
            // i = 9 → last row

            int num;

            // For the first 5 rows, numbers increase
            if (i <= 5) {
                num = i;
                // i = 1 → num = 1
                // i = 2 → num = 2
                // i = 3 → num = 3
                // i = 4 → num = 4
                // i = 5 → num = 5
            }

            // For the last 4 rows, numbers decrease
            else {
                num = 10 - i;
                // i = 6 → num = 4
                // i = 7 → num = 3
                // i = 8 → num = 2
                // i = 9 → num = 1
            }

            // Print spaces before the first number
            for (int j = 1; j <= 5 - num; j++) {
                // As num increases, spaces decrease
                // As num decreases, spaces increase

                System.out.print("  ");
            }

            // Print the first number
            System.out.print(num);

            // Print spaces between the two numbers
            if (num > 1) {
                // For num = 2, 3, 4, 5
                // we need spaces between the two numbers

                for (int j = 1; j <= 2 * num - 3; j++) {
                    // Number of spaces:
                    //
                    // num = 2 → 1 space
                    // num = 3 → 3 spaces
                    // num = 4 → 5 spaces
                    // num = 5 → 7 spaces

                    System.out.print("  ");
                }

                // Print the second number
                System.out.print(num);
            }

            // Move to the next row
            System.out.println();
        }
    }
}