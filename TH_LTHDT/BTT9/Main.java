package BTT9;

import java.util.ArrayList;
import java.util.Scanner;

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