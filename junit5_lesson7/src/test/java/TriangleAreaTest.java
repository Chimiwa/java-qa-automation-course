import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TriangleAreaTest {
    @Test
    void calculateArea() {
        assertEquals(25.0,
                TriangleArea.calculate(10, 5));
    }
    @Test
    void invalidArguments() {
        assertThrows(
                IllegalArgumentException.class,
                () -> TriangleArea.calculate(-1, 5)
        );
    }
}