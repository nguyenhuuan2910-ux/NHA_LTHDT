public class SachGiaoKhoa extends Sach {
    private boolean sachMoi;

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        double donGia, int soLuong, boolean sachMoi) throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        this.sachMoi = sachMoi;
    }

    public boolean isSachMoi() { return sachMoi; }
    public void setSachMoi(boolean sachMoi) { this.sachMoi = sachMoi; }

    // Sach moi: 100% gia. Sach cu: 50% gia
    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        return sachMoi ? tien : tien * 0.5;
    }

    @Override
    public String toFileString() {
        return "GK;" + super.toFileString() + ";" + sachMoi;
    }

    @Override
    public String toString() {
        return "[Giao khoa] " + super.toString()
                + " | Tinh trang: " + (sachMoi ? "Moi" : "Cu")
                + String.format(" | Thanh tien: %,.0f", tinhThanhTien());
    }
}
