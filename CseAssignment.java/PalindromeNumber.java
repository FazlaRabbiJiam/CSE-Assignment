import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        int originalNum = num;
        int reverse = 0;

        while (num != 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (originalNum == reverse) {
            System.out.println(originalNum + " is a Palindrome Number");
        } else {
            System.out.println(originalNum + " is not a Palindrome Number");
        }
    }
}