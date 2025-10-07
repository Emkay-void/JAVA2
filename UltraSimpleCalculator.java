import java.util.Scanner;

public class UltraSimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter The First Number : ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter The Operator (+ - * /) : ");
        char operator = scanner.next().charAt(0);
        System.out.print("Enter The Second Number : ");
        double num2 = scanner.nextDouble();
        
        double result = switch (operator) {
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case '*' -> num1 * num2;
            case '/' -> num1 / num2;
            default -> 0;
        };
        
        System.out.println("Result : " +  result);
        scanner.close();
    }
}
