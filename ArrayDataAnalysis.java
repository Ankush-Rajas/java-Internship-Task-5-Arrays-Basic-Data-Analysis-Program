import java.util.Scanner;

public class ArrayDataAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------- SINGLE DIMENSIONAL ARRAY ----------
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n]; // 1D array
        int sum = 0;

        try {
            // Input elements
            for (int i = 0; i < n; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                numbers[i] = sc.nextInt();
                sum += numbers[i];
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error occurred!");
        }

        // Initialize min & max
        int max = numbers[0];
        int min = numbers[0];

        // Find max and min
        for (int i = 1; i < n; i++) {
            if (numbers[i] > max)
                max = numbers[i];

            if (numbers[i] < min)
                min = numbers[i];
        }

        double average = (double) sum / n;

        // ---------- MANUAL SORTING (BUBBLE SORT) ----------
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Swap elements
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        // ---------- FORMATTED OUTPUT ----------
        System.out.println("\n--- Data Analysis Results ---");
        System.out.printf("Sum       : %d%n", sum);
        System.out.printf("Average   : %.2f%n", average);
        System.out.printf("Maximum   : %d%n", max);
        System.out.printf("Minimum   : %d%n", min);

        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        // ---------- MULTI-DIMENSIONAL ARRAY ----------
        System.out.println("\n\n--- 2D Array Example (Marks Table) ---");

        int[][] marks = {
                {78, 85, 90},
                {67, 72, 80},
                {88, 91, 95}
        };

        // Display 2D array using loops
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
