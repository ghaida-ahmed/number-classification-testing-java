import org.junit.experimental.theories.DataPoints;
import org.junit.experimental.theories.Theories;
import org.junit.experimental.theories.Theory;
import org.junit.runner.RunWith;
import static org.junit.Assert.*;
import static org.junit.Assume.*;

@RunWith(Theories.class)
public class TheoriesTest {

    @DataPoints
    public static int[] values = {
        Integer.MIN_VALUE, -100, -1, 0, 1, 5, 10, 11, 100, Integer.MAX_VALUE
    };

    @Theory
    public void negativeNumbersReturnNegative(int n) {
        assumeTrue(n < 0);
        assertEquals("Negative", NumberClassifier.classify(n));
    }

    @Theory
    public void zeroReturnsZero(int n) {
        assumeTrue(n == 0);
        assertEquals("Zero", NumberClassifier.classify(n));
    }

    @Theory
    public void smallNumbersReturnSmall(int n) {
        assumeTrue(n >= 1 && n <= 10);
        assertEquals("Small", NumberClassifier.classify(n));
    }

    @Theory
    public void largeNumbersReturnLarge(int n) {
        assumeTrue(n > 10);
        assertEquals("Large", NumberClassifier.classify(n));
    }

    @Theory
    public void classifyNeverReturnsNull(int n) {
        assertNotNull(NumberClassifier.classify(n));
    }

    @Theory
    public void resultIsAlwaysOneOfFourCategories(int n) {
        String result = NumberClassifier.classify(n);

        assertTrue(result.equals("Negative") ||
                   result.equals("Zero") ||
                   result.equals("Small") ||
                   result.equals("Large"));
    }
}