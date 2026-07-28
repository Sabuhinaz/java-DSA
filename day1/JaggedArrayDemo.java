import java.util.Scanner;

public class JaggedArrayDemo {
    public static void main(String[] args) {

        int size = 0;

        System.out.println("Enter the rows");

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();

        int[][] arrs = new int[rows][];

        for (int i = 0; i < arrs.length; i++) {

            System.out.print("\nEnter the number of columns in row " + (i + 1) + ": ");

            int column = sc.nextInt();

            arrs[i] = new int[column];

            for (int j = 0; j < column; j++) {
                arrs[i][j] = sc.nextInt();
            }
        }

        System.out.println("The jagged array is:");

        for (int[] row : arrs) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}