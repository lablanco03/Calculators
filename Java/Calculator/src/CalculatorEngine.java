public class CalculatorEngine {
    
    // Performs basic arithmetic operations
    public double calculate (double a, String operator, double b) {
        
        double result = switch (operator) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "×" -> a * b;
            case "÷" -> {
                if (b == 0.0) {
                    throw new ArithmeticException(
                        "Division by zero is not allowed."
                    );
                }
                yield a / b;
            }
            default -> throw new IllegalArgumentException(
                "Unsupported operator: " + operator
            );
        };
        return validateResult(result);
    }

    // Calculates the square root of a number
    public double squareRoot(double number) {
        if (number < 0) {
            throw new ArithmeticException(
                "Square root is not allowed on negative numbers."
            );
        }
        return validateResult(Math.sqrt(number));
    }

    // Changes the sign of a number
    public double changeSign(double number) {
        return validateResult(number * -1);
    }

    // Converts a number to a percentage
    public double percentage(double number) {
        return validateResult(number / 100);
    }

    // Validates that the result is a finite number
    private double validateResult(double result) {
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("The result is not a finite number.");
        }
        return result;
    }

}