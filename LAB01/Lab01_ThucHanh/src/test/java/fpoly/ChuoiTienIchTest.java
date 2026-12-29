package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChuoiTienIchTest {

    private final ChuoiTienIch chuoi = new ChuoiTienIch();

    @Test
    void daoNguocChuoi() {
        assertEquals("cba", chuoi.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "Chuỗi {0} là đối xứng")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    void nhanDienChuoiDoiXung(String input) {
        assertTrue(chuoi.laDoiXung(input));
    }

    @ParameterizedTest(name = "Đếm nguyên âm trong {0} được {1}")
    @CsvSource({
        "java, 2",
        "fpoly, 2",
        "xyz, 1",
        "bcd, 0"
    })
    void demNguyenAm(String input, int expected) {
        assertEquals(expected, chuoi.demNguyenAm(input));
    }
}
