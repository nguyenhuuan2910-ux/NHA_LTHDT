public class KhongTimThaySachException extends Exception {
    public KhongTimThaySachException(String maSach) {
        super("Khong tim thay sach co ma: " + maSach);
    }
}
