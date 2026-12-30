package BTTH10;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(double donGia, int soLuong, double thue) {
        super(donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }
}
