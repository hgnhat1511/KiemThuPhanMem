package fpoly;

/** Các hàm toán học trong bài tập thêm của Lab 1. */
public class MathUtils {

    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public int max(int a, int b, int c) {
        return Math.max(Math.max(a, b), c);
    }
}
