import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Unit tests for CalculatorEngine: basic operations, error handling and numeric transformations
class CalculatorEngineTest {

    // Engine instance shared by all test cases
    private final CalculatorEngine engine = new CalculatorEngine();

    // Verifies that adding two numbers returns the expected sum
    @Test
    void shouldAddTwoNumbers() {
        // Arrange
        double a = 8;
        double b = 3;

        // Act
        double result = engine.calculate(a, "+", b);

        // Assert
        assertEquals(11, result, 0.000001);
    }

    // Verifies that subtracting two numbers returns the expected difference
    @Test
    void shouldSubtractTwoNumbers() {
        double result = engine.calculate(8, "-", 3);

        assertEquals(5, result, 0.000001);
    }

    // Verifies that multiplying two numbers returns the expected product
    @Test
    void shouldMultiplyTwoNumbers() {
        double result = engine.calculate(8, "×", 3);

        assertEquals(24, result, 0.000001);
    }

    // Verifies that dividing two numbers returns the expected quotient
    @Test
    void shouldDivideTwoNumbers() {
        double result = engine.calculate(8, "÷", 2);

        assertEquals(4, result, 0.000001);
    }

    // Verifies that division by zero throws an ArithmeticException
    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> {
            engine.calculate(8, "÷", 0);
        });
    }

    // Verifies that an invalid operator throws an IllegalArgumentException
    @Test
    void shouldThrowExceptionWhenOperatorIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            engine.calculate(8, "?", 3);
        });
    }

    // Verifies that the square root of a positive number is calculated correctly
    @Test
    void shouldCalculateSquareRoot() {
        double result = engine.squareRoot(25);

        assertEquals(5, result, 0.000001);
    }

    // Verifies that the square root of a negative number throws an ArithmeticException
    @Test
    void shouldThrowExceptionWhenSquareRootOfNegativeNumber() {
        assertThrows(ArithmeticException.class, () -> {
            engine.squareRoot(-25);
        });
    }

    // Verifies that a positive number changes correctly to negative
    @Test
    void shouldChangePositiveNumberToNegative() {
        double result = engine.changeSign(8);
        assertEquals(-8, result, 0.000001);
    }

    // Verifies that a negative number changes correctly to positive
    @Test
    void shouldChangeNegativeNumberToPositive() {
        double result = engine.changeSign(-8);
        assertEquals(8, result, 0.000001);
    }

    // Verifies that percentage converts 50 into 0.5
    @Test
    void shouldCalculatePercentage() {
        double result = engine.percentage(50);
        assertEquals(0.5, result, 0.000001);
    }

    // Verifies that percentage of zero returns zero
    @Test
    void shouldCalculateZeroPercentage() {
        double result = engine.percentage(0);
        assertEquals(0, result, 0.000001);
    }

    // Verifies that percentage of a negative number returns a negative decimal
    @Test
    void shouldCalculateNegativePercentage() {
        double result = engine.percentage(-25);
        assertEquals(-0.25, result, 0.000001);
    }

    // Verifies that an operation producing infinity throws an ArithmeticException
    @Test
    void shouldThrowExceptionWhenResultIsInfinite() {
        assertThrows(ArithmeticException.class, () -> {
            engine.calculate(Double.MAX_VALUE, "+", Double.MAX_VALUE);
        });
    }

    // Verifies that changing the sign of NaN throws an ArithmeticException
    @Test
    void shouldThrowExceptionWhenResultIsNaN() {
        assertThrows(ArithmeticException.class, () -> {
            engine.changeSign(Double.NaN);
        });
    }

}
