import org.testng.Assert;
import org.testng.annotations.Test;
public class TriangleAreaTest {
    @Test
    public void testArea() {
        Assert.assertEquals(TriangleArea.calculate(10, 5), 25.0);
    }
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeBase() {
        TriangleArea.calculate(-10, 5);
    }
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeHeight() {
        TriangleArea.calculate(10, -5);
    }
}