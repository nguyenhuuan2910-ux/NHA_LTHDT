import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // ===== Them, sua, xoa, tim =====
    public void them(Sach s) throws DuLieuKhongHopLeException {
        if (tonTai(s.getMaSach())) {
            throw new DuLieuKhongHopLeException("Trung ma sach: " + s.getMaSach());
        }
        ds.add(s);
    }

    public boolean tonTai(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return true;
        }
        return false;
    }

    public Sach timTheoMa(String ma) throws KhongTimThaySachException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return s;
        }
        throw new KhongTimThaySachException(ma);
    }

    // Thay sach cu bang sach moi co cung ma
    public void sua(Sach moi) throws KhongTimThaySachException {
        Sach cu = timTheoMa(moi.getMaSach());
        ds.set(ds.indexOf(cu), moi);
    }

    public void xoa(String ma) throws KhongTimThaySachException {
        ds.remove(timTheoMa(ma));
    }

    public void timTheoTen(String tuKhoa) {
        boolean coKetQua = false;
        for (Sach s : ds) {
            if (s.getTenSach().toLowerCase().contains(tuKhoa.toLowerCase())) {
                System.out.println(s);
                coKetQua = true;
            }
        }
        if (!coKetQua) System.out.println("Khong co sach phu hop.");
    }

    // ===== Hien thi, thong ke =====
    public void hienThi() {
        if (ds.isEmpty()) System.out.println("Danh sach rong.");
        for (Sach s : ds) {
            System.out.println(s); // da hinh: tu goi toString() cua lop con
        }
    }

    public void thongKeTien() {
        double tongGK = 0, tongTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tongGK += s.tinhThanhTien();
            else tongTK += s.tinhThanhTien();
        }
        System.out.printf("Tong tien sach giao khoa: %,.0f%n", tongGK);
        System.out.printf("Tong tien sach tham khao: %,.0f%n", tongTK);
        System.out.printf("Tong tien tat ca sach:    %,.0f%n", tongGK + tongTK);
    }

    public void trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) System.out.println("Khong co sach tham khao.");
        else System.out.printf("Trung binh don gia sach tham khao: %,.0f%n", tong / dem);
    }

    public void xuatGiaoKhoaTheoNXB(String nxb) {
        boolean coKetQua = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                coKetQua = true;
            }
        }
        if (!coKetQua) System.out.println("Khong co sach giao khoa cua NXB nay.");
    }

    // ===== Ghi va doc file =====
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile, StandardCharsets.UTF_8))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    public void docFile(String tenFile) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile, StandardCharsets.UTF_8))) {
            ds.clear(); // chi xoa du lieu cu khi da mo duoc file
            String dong;
            int soDong = 0;
            while ((dong = br.readLine()) != null) {
                soDong++;
                try {
                    them(taoSach(dong));
                } catch (DuLieuKhongHopLeException e) {
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }
        }
        System.out.println("Da doc " + ds.size() + " sach hop le.");
    }

    // Kiem tra du lieu va tao doi tuong tu 1 dong trong file
    private Sach taoSach(String dong) throws DuLieuKhongHopLeException {
        String[] p = dong.split(";");
        if (p.length != 8) throw new DuLieuKhongHopLeException("Sai so truong du lieu");
        try {
            String ma = p[1], ten = p[2], nxb = p[3];
            int nam = Integer.parseInt(p[4]);
            double gia = Double.parseDouble(p[5]);
            int sl = Integer.parseInt(p[6]);
            if (p[0].equals("GK")) {
                if (!p[7].equals("true") && !p[7].equals("false")) {
                    throw new DuLieuKhongHopLeException("Tinh trang sai");
                }
                return new SachGiaoKhoa(ma, ten, nxb, nam, gia, sl, Boolean.parseBoolean(p[7]));
            }
            if (p[0].equals("TK")) {
                return new SachThamKhao(ma, ten, nxb, nam, gia, sl, Double.parseDouble(p[7]));
            }
            throw new DuLieuKhongHopLeException("Loai sach khong hop le");
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Sai dinh dang so");
        }
    }
}
