import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        taoDuLieuMau(ds);
        int chon;
        do {
            System.out.println("\n========== QUAN LY THU VIEN ==========");
            System.out.println("1. Them sach          2. Sua sach");
            System.out.println("3. Xoa sach           4. Tim theo ma");
            System.out.println("5. Tim theo ten       6. Hien thi danh sach");
            System.out.println("7. Thong ke tong tien");
            System.out.println("8. Trung binh don gia sach tham khao");
            System.out.println("9. Xuat sach giao khoa theo NXB");
            System.out.println("10. Ghi file          11. Doc file");
            System.out.println("0. Thoat");
            chon = nhapSoNguyen("Chon: ");
            try {
                switch (chon) {
                    case 1: {
                        ds.them(nhapSach(nhapChuoi("Ma sach: ")));
                        System.out.println("Da them.");
                        break;
                    }
                    case 2: {
                        String ma = ds.timTheoMa(nhapChuoi("Ma sach can sua: ")).getMaSach();
                        ds.sua(nhapSach(ma));
                        System.out.println("Da sua.");
                        break;
                    }
                    case 3:
                        ds.xoa(nhapChuoi("Ma sach can xoa: "));
                        System.out.println("Da xoa.");
                        break;
                    case 4:
                        System.out.println(ds.timTheoMa(nhapChuoi("Ma sach: ")));
                        break;
                    case 5:
                        ds.timTheoTen(nhapChuoi("Tu khoa: "));
                        break;
                    case 6:
                        ds.hienThi();
                        break;
                    case 7:
                        ds.thongKeTien();
                        break;
                    case 8:
                        ds.trungBinhDonGiaThamKhao();
                        break;
                    case 9:
                        ds.xuatGiaoKhoaTheoNXB(nhapChuoi("Nha xuat ban: "));
                        break;
                    case 10:
                        ds.ghiFile(TEN_FILE);
                        System.out.println("Da ghi file " + TEN_FILE);
                        break;
                    case 11:
                        ds.docFile(TEN_FILE);
                        break;
                    case 0:
                        System.out.println("Tam biet!");
                        break;
                    default:
                        System.out.println("Chon sai, moi chon lai.");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);
    }

    // Tao san doi tuong de demo
    private static void taoDuLieuMau(DSSach ds) {
        try {
            ds.them(new SachGiaoKhoa("GK01", "Toan 12", "Giao Duc", 2024, 20000, 10, true));
            ds.them(new SachGiaoKhoa("GK02", "Van 12", "Giao Duc", 2022, 18000, 5, false));
            ds.them(new SachThamKhao("TK01", "Lap trinh Java", "Tre", 2023, 90000, 3, 5000));
            ds.them(new SachThamKhao("TK02", "Cau truc du lieu", "Giao Duc", 2021, 70000, 2, 4000));
        } catch (DuLieuKhongHopLeException e) {
            System.out.println("Loi du lieu mau: " + e.getMessage());
        }
    }

    private static Sach nhapSach(String ma) throws DuLieuKhongHopLeException {
        int loai = nhapSoNguyen("Loai (1-Giao khoa, 2-Tham khao): ");
        if (loai != 1 && loai != 2) throw new DuLieuKhongHopLeException("Loai sach phai la 1 hoac 2");
        String ten = nhapChuoi("Ten sach: ");
        String nxb = nhapChuoi("Nha xuat ban: ");
        int nam = nhapSoNguyen("Nam xuat ban: ");
        double gia = nhapSoThuc("Don gia: ");
        int sl = nhapSoNguyen("So luong: ");
        if (loai == 1) {
            int tinhTrang = nhapSoNguyen("Tinh trang (1-Moi, 0-Cu): ");
            if (tinhTrang != 0 && tinhTrang != 1) throw new DuLieuKhongHopLeException("Tinh trang phai la 1 hoac 0");
            return new SachGiaoKhoa(ma, ten, nxb, nam, gia, sl, tinhTrang == 1);
        }
        return new SachThamKhao(ma, ten, nxb, nam, gia, sl, nhapSoThuc("Thue: "));
    }

    private static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine().trim();
    }

    // Nhap lai cho den khi dung la so
    private static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                return Integer.parseInt(nhapChuoi(thongBao));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
            }
        }
    }

    private static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                return Double.parseDouble(nhapChuoi(thongBao));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
            }
        }
    }
}
