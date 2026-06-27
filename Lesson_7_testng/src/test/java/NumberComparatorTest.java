import org.testng.Assert;
import org.testng.annotations.Test;
public class NumberComparatorTest {
    @Test
    public void testFirstGreater() {
        Assert.assertEquals(NumberComparator.compare(10, 5), 1);
    }
    @Test
    public void testSecondGreater() {
        Assert.assertEquals(NumberComparator.compare(5, 10), -1);
    }
    @Test
    public void testEqualNumbers() {
        Assert.assertEquals(NumberComparator.compare(7, 7), 0);
    }
}