package BTT9;

import java.util.Scanner;


abstract class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach() {}

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() { return maSach; }
    public String getNgayNhap() { return ngayNhap; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }
    public String getNhaXuatBan() { return nhaXuatBan; }

    public abstract double tinhThanhTien();

    public void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        maSach = scanner.nextLine();
        System.out.print("Nhập ngày nhập (dd/MM/yyyy): ");
        ngayNhap = scanner.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập số lượng: ");
        soLuong = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập nhà xuất bản: ");
        nhaXuatBan = scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("Mã sách: %-10s | Ngày nhập: %-12s | Đơn giá: %-10.2f | Số lượng: %-5d | NXB: %-15s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }
}

// Lớp Sách giáo khoa
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() { super(); }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("mới")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tình trạng sách (mới/cũ): ");
        tinhTrang = scanner.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tình trạng: %-5s | Thành tiền: %.2f\n", tinhTrang, tinhThanhTien());
    }
}

// Lớp Sách tham khảo
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() { super(); }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập thuế: ");
        thue = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thuế: %-10.2f | Thành tiền: %.2f\n", thue, tinhThanhTien());
    }
}
