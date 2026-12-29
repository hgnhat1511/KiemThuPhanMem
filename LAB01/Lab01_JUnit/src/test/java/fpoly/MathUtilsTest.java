package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MathUtilsTest {

    private final MathUtils math = new MathUtils();

    @ParameterizedTest(name = "{0} là số nguyên tố")
    @ValueSource(ints = {2, 3, 5, 13, 97})
    void isPrimeForPrimeNumbers(int number) {
        assertTrue(math.isPrime(number));
    }

    @ParameterizedTest(name = "{0} không là số nguyên tố")
    @ValueSource(ints = {-5, 0, 1, 4, 100})
    void isPrimeForNonPrimeNumbers(int number) {
        assertFalse(math.isPrime(number));
    }

    @ParameterizedTest(name = "max({0}, {1}, {2}) = {3}")
    @CsvSource({
        "1, 2, 3, 3",
        "9, 2, 3, 9",
        "1, 8, 3, 8",
        "-1, -2, -3, -1",
        "5, 5, 5, 5"
    })
    void maxReturnsLargestValue(int a, int b, int c, int expected) {
        assertEquals(expected, math.max(a, b, c));
    }
}
