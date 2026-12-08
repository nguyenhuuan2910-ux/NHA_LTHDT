package BTTH10;

public abstract class Sach implements IThanhtien {
    protected double donGia;
    protected int soLuong;

    public Sach(double donGia, int soLuong) {
        this.donGia = donGia;
        this.soLuong = soLuong;
    }
}