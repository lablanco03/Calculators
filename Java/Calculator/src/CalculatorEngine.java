public class CalculatorEngine {
    
    // Performs basic arithmetic operations
    public double calculte (double a, String operator, double b) {
        
        return switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "×" -> a * b;
            case "÷" -> a / b;
            default -> throw new IllegalArgumentException(
                "Unsupported operator: " + operator
            );
        };
    }

    // Calculates the square root of a number
    public double squareRoot(double number) {
        return Math.sqrt(number);
    }

    // Changes the sign of a number
    public double changeSign(double number) {
        return number * -1;
    }

    // Converts a number to a percentage
    public double percentage(double number) {
        return number / 100;
    }
}