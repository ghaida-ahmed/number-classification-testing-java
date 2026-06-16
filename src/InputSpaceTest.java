import org.junit.Test;
import static org.junit.Assert.*;

public class InputSpaceTest {

    @Test
    public void testNegative_typical() {
        assertEquals("Negative", NumberClassifier.classify(-1));
    }

    @Test
    public void testNegative_large() {
        assertEquals("Negative", NumberClassifier.classify(-100));
    }

    @Test
    public void testNegative_boundary_minValue() {
        assertEquals("Negative", NumberClassifier.classify(Integer.MIN_VALUE));
    }

    @Test
    public void testZero() {
        assertEquals("Zero", NumberClassifier.classify(0));
    }

    @Test
    public void testSmall_boundary_lower() {
        assertEquals("Small", NumberClassifier.classify(1));
    }

    @Test
    public void testSmall_typical() {
        assertEquals("Small", NumberClassifier.classify(5));
    }

    @Test
    public void testSmall_boundary_upper() {
        assertEquals("Small", NumberClassifier.classify(10));
    }

    @Test
    public void testLarge_boundary_lower() {
        assertEquals("Large", NumberClassifier.classify(11));
    }

    @Test
    public void testLarge_typical() {
        assertEquals("Large", NumberClassifier.classify(100));
    }

    @Test
    public void testLarge_boundary_maxValue() {
        assertEquals("Large", NumberClassifier.classify(Integer.MAX_VALUE));
    }
}