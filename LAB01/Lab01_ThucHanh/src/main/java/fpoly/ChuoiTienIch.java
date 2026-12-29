package fpoly;

/** Các thao tác chuỗi theo yêu cầu TH3. */
public class ChuoiTienIch {

    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String normalized = s.toLowerCase();
        return normalized.equals(daoNguoc(normalized));
    }

    public int demNguyenAm(String s) {
        int count = 0;
        String normalized = s.toLowerCase();
        for (int i = 0; i < normalized.length(); i++) {
            if ("aeiouy".indexOf(normalized.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }
}
