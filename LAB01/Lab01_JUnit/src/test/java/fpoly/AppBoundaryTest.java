package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppBoundaryTest {

    private final App app = new App();

    @ParameterizedTest(name = "Giá trị biên {0} là số chẵn")
    @ValueSource(ints = {0, -6})
    void isEvenNumberHandlesZeroAndNegativeEvenNumber(int number) {
        assertTrue(app.isEvenNumber(number));
    }
}
