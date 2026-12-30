package BTTH10;
public class Main {
    public static void main(String[] args) {
        Sach s1 = new SachGiaoKhoa(20000, 5, true);
        Sach s2 = new SachThamKhao(50000, 2, 10000);

        System.out.println("Tiền SGK: " + s1.tinhThanhTien());
        System.out.println("Tiền STK: " + s2.tinhThanhTien());
    }
}