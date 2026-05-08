import java.util.Scanner;

public class FibonacciSeries{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter numbers: ");
        int n = input.nextInt() ;

        int num1 = 0,  num2 = 1 ;
         int totalsum = 0 ;


        System.out.print("Fibonacci Series: ");

        for(int i = 1; i <= n; i++){
            System.out.print(num1 + " ");

            totalsum += num1;

            int next = num1 + num2;



            num1 = num2;
            num2 = next;
        }
        System.out.println("totalsum: " + totalsum);
    }
}

