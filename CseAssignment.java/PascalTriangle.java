import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        for (int i = 0; i < rows; i++) {

            int number = 1;

            // Space print
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // Number print
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");

                number = number * (i - j) / (j + 1);
            }

            System.out.println();
        }
    }
}