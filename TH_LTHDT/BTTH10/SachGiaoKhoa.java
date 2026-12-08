package BTTH10;

public class SachGiaoKhoa extends Sach {
    private boolean laSachMoi;

    public SachGiaoKhoa(double donGia, int soLuong, boolean laSachMoi) {
        super(donGia, soLuong);
        this.laSachMoi = laSachMoi;
    }

    @Override
    public double tinhThanhTien() {
        return laSachMoi ? soLuong * donGia : soLuong * donGia * 0.5;
    }
}