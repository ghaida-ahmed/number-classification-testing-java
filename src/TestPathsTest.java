import org.junit.Test;
import static org.junit.Assert.*;

public class TestPathsTest {

    @Test
    public void testPath1_Negative() {
        assertEquals("Negative", NumberClassifier.classify(-1));
    }

    @Test
    public void testPath1_NegativeBoundary() {
        assertEquals("Negative", NumberClassifier.classify(Integer.MIN_VALUE));
    }

    @Test
    public void testPath2_Zero() {
        assertEquals("Zero", NumberClassifier.classify(0));
    }

    @Test
    public void testPath3_Small_LowerBoundary() {
        assertEquals("Small", NumberClassifier.classify(1));
    }

    @Test
    public void testPath3_Small_Middle() {
        assertEquals("Small", NumberClassifier.classify(5));
    }

    @Test
    public void testPath3_Small_UpperBoundary() {
        assertEquals("Small", NumberClassifier.classify(10));
    }

    @Test
    public void testPath4_Large_LowerBoundary() {
        assertEquals("Large", NumberClassifier.classify(11));
    }

    @Test
    public void testPath4_Large_Typical() {
        assertEquals("Large", NumberClassifier.classify(1000));
    }

    @Test
    public void testPath4_Large_MaxBoundary() {
        assertEquals("Large", NumberClassifier.classify(Integer.MAX_VALUE));
    }
}