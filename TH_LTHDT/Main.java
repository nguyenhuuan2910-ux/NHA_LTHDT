
import java.util.ArrayList;
import java.util.Scanner;

// Lớp cơ sở Sach (không có từ khóa public)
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

// Lớp chính chứa hàm main (giữ từ khóa public, tên file bắt buộc là Main.java)
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n--- CHƯƠNG TRÌNH QUẢN LÝ SÁCH THƯ VIỆN ---");
            System.out.println("1. Thêm sách giáo khoa");
            System.out.println("2. Thêm sách tham khảo");
            System.out.println("3. Xuất danh sách các loại sách");
            System.out.println("4. Tính tổng thành tiền cho từng loại");
            System.out.println("5. Tính trung bình cộng đơn giá các sách tham khảo");
            System.out.println("6. Xuất sách giáo khoa của nhà xuất bản X");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            chon = Integer.parseInt(scanner.nextLine());

            switch (chon) {
                case 1:
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhap();
                    danhSachSach.add(sgk);
                    break;
                case 2:
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhap();
                    danhSachSach.add(stk);
                    break;
                case 3:
                    for (Sach s : danhSachSach) {
                        s.xuat();
                    }
                    break;
                case 4:
                    double tongTienSGK = 0, tongTienSTK = 0;
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachGiaoKhoa) tongTienSGK += s.tinhThanhTien();
                        else if (s instanceof SachThamKhao) tongTienSTK += s.tinhThanhTien();
                    }
                    System.out.println("Tổng tiền SGK: " + tongTienSGK);
                    System.out.println("Tổng tiền STK: " + tongTienSTK);
                    break;
                case 5:
                    double tongDonGiaSTK = 0;
                    int demSTK = 0;
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachThamKhao) {
                            tongDonGiaSTK += s.getDonGia();
                            demSTK++;
                        }
                    }
                    if (demSTK > 0) System.out.println("TBC đơn giá STK: " + (tongDonGiaSTK / demSTK));
                    else System.out.println("Không có sách tham khảo!");
                    break;
                case 6:
                    System.out.print("Nhập NXB X: ");
                    String nxbX = scanner.nextLine();
                    for (Sach s : danhSachSach) {
                        if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                            s.xuat();
                        }
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
        scanner.close();
    }
}