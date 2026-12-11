import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class calcitest {
    calci c = new calci();

    @Test public void testAdd()      { assertEquals(5, c.add(2, 3)); }
    @Test public void testSubtract() { assertEquals(1, c.subtract(3, 2)); }
    @Test public void testMultiply() { assertEquals(6, c.multiply(2, 3)); }
    @Test public void testDivide()   { assertEquals(2, c.divide(6, 3)); }
    @Test(expected = ArithmeticException.class)
    public void testDivideByZero()   { c.divide(5, 0); }
}
