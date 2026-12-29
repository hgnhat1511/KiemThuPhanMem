package fpoly;

/** Các phép tính cơ bản theo yêu cầu TH1. */
public class MayTinh {

    public int cong(int a, int b) {
        return a + b;
    }

    public int tru(int a, int b) {
        return a - b;
    }

    public int nhan(int a, int b) {
        return a * b;
    }

    public boolean laSoDuong(int n) {
        return n > 0;
    }
}
