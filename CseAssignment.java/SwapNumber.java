import java.util.Scanner;
public class SwapNumber{
    public static void main(String[] args) {
        Scanner sw = new Scanner(System.in);

        System.out.print("first number: ");
        int a = sw.nextInt();
        System.out.print("second number: ");
        int b = sw.nextInt();

        a = a + b; 
        b = a - b; 
        a = a - b;  

       System.out.println("a = " + a);
       System.out.println("b = " + b);
    }
}