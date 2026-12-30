public class SachThamKhao extends Sach {
    private double thue; // tien thue cho ca lo sach

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        double donGia, int soLuong, double thue) throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() { return thue; }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (!(thue >= 0) || Double.isInfinite(thue)) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return "TK;" + super.toFileString() + ";" + thue;
    }

    @Override
    public String toString() {
        return "[Tham khao] " + super.toString()
                + String.format(" | Thue: %,.0f | Thanh tien: %,.0f", thue, tinhThanhTien());
    }
}
