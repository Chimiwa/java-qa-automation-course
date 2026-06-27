import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class NumberComparatorTest {
    @Test
    void firstGreater() {
        assertEquals(1,
                NumberComparator.compare(10, 5));
    }
    @Test
    void secondGreater() {
        assertEquals(-1,
                NumberComparator.compare(5, 10));
    }
    @Test
    void numbersEqual() {
        assertEquals(0,
                NumberComparator.compare(7, 7));
    }
}