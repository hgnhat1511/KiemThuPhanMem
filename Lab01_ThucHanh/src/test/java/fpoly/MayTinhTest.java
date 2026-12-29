package fpoly;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MayTinhTest {

    private final MayTinh mt = new MayTinh();

    @Test
    void congHaiSoDuong() {
        int ketQua = mt.cong(2, 3);
        assertEquals(5, ketQua);
    }

    @Test
    void truHaiSo() {
        assertEquals(-1, mt.tru(2, 3));
    }

    @Test
    void nhanVoiKhong() {
        assertEquals(0, mt.nhan(7, 0));
    }

    @Test
    void kiemTraSoDuongVaBienKhong() {
        assertTrue(mt.laSoDuong(10));
        assertFalse(mt.laSoDuong(0));
        assertFalse(mt.laSoDuong(-4));
    }
}
