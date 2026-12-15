import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class FactorialTest {

    // Equivalence class: n < 0
    @Test
    public void factorialRejectsNegativeBoundary() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
    }

    @Test
    public void factorialRejectsNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-25));
    }

    // Equivalence class: 0 <= n <= 12
    @Test
    public void factorialOfZeroIsOne() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    public void factorialOfOneIsOne() {
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    public void factorialOfFiveIsOneHundredTwenty() {
        assertEquals(120, Factorial.factorial(5));
    }

    @Test
    public void factorialOfElevenIsCorrect() {
        assertEquals(39916800, Factorial.factorial(11));
    }

    @Test
    public void factorialOfTwelveIsCorrect() {
        assertEquals(479001600, Factorial.factorial(12));
    }

    // Equivalence class: n > 12
    @Test
    public void factorialRejectsValueAboveUpperBoundary() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(13));
    }

    @Test
    public void factorialRejectsValueAboveRange() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(123));
    }
}
