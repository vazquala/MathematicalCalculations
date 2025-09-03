public class MathematicalCalculations {
    public static void main(String[] args) {
        //Sum of numbers 1 to 100
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println("Sum of numbers 1 to 100: " + sum);

        System.out.println(); // Empty line

        //Factorial of 8
        int factorial = 1;
        for (int i = 8; i > 0; i--) {
            factorial = factorial * i;
        }
        System.out.println("Factorial of 8: " + factorial);

        System.out.println(); // Empty line

        //Multiplication table for 7
        System.out.println("Multiplication table for 7:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i + " = " + 7*i);
        }

        System.out.println(); // Empty line

        //Sum of even numbers 2 to 50
        int evenSum = 0;
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0) {
                evenSum = evenSum + i;
            }
        }
        System.out.println("Sum of even numbers 2 to 50: " + evenSum);
    }
}