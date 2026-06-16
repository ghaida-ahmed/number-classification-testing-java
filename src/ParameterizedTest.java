
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class ParameterizedTest {

    private int input;
    private String expected;

    public ParameterizedTest(int input, String expected) {
        this.input = input;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            { -1, "Negative" },
            { -100, "Negative" },
            { Integer.MIN_VALUE, "Negative" },
            { 0, "Zero" },
            { 1, "Small" },
            { 5, "Small" },
            { 10, "Small" },
            { 11, "Large" },
            { 100, "Large" },
            { Integer.MAX_VALUE, "Large" }
        });
    }

    @Test
    public void testClassify() {
        assertEquals(expected, NumberClassifier.classify(input));
    }
}