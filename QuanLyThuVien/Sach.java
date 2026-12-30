import java.time.Year;

// Lop truu tuong: khong the tao doi tuong truc tiep bang new Sach()
public abstract class Sach implements ITinhTien {
    // Dong goi: thuoc tinh private, truy cap qua getter/setter
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    // Chuoi khong duoc rong va khong chua ';' (vi ';' dung de ngan cach trong file)
    private String kiemTraChuoi(String giaTri, String tenTruong) throws DuLieuKhongHopLeException {
        if (giaTri == null || giaTri.trim().isEmpty() || giaTri.contains(";")) {
            throw new DuLieuKhongHopLeException(tenTruong + " khong duoc rong va khong chua dau ';'");
        }
        return giaTri.trim();
    }

    public String getMaSach() { return maSach; }
    public String getTenSach() { return tenSach; }
    public String getNhaXuatBan() { return nhaXuatBan; }
    public int getNamXuatBan() { return namXuatBan; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        this.maSach = kiemTraChuoi(maSach, "Ma sach");
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        this.tenSach = kiemTraChuoi(tenSach, "Ten sach");
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nha xuat ban");
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException("Nam xuat ban phai tu 1900 den " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (!(donGia > 0) || Double.isInfinite(donGia)) {
            throw new DuLieuKhongHopLeException("Don gia phai lon hon 0");
        }
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLeException("So luong phai lon hon 0");
        }
        this.soLuong = soLuong;
    }

    // Chuyen doi tuong thanh 1 dong de ghi file
    public String toFileString() {
        return maSach + ";" + tenSach + ";" + nhaXuatBan + ";" + namXuatBan + ";" + donGia + ";" + soLuong;
    }

    @Override
    public String toString() {
        return String.format("Ma: %s | Ten: %s | NXB: %s | Nam: %d | Don gia: %,.0f | SL: %d",
                maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
}
