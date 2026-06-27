import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CalculatorTest {
    @Test
    void addTest() {
        assertEquals(7, Calculator.add(3, 4));
    }
    @Test
    void subtractTest() {
        assertEquals(2, Calculator.subtract(5, 3));
    }
    @Test
    void multiplyTest() {
        assertEquals(15, Calculator.multiply(3, 5));
    }
    @Test
    void divideTest() {
        assertEquals(2.5, Calculator.divide(5, 2));
    }
    @Test
    void divideByZero() {
        assertThrows(
                ArithmeticException.class,
                () -> Calculator.divide(5, 0)
        );
    }
}