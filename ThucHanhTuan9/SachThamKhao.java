import java.util.Scanner;

// Tuần 9, Tuần 10
public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, int namXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thuế không được âm!");
        }
        this.thue = thue;
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                System.out.print("  Nhập tiền thuế (>= 0): ");
                setThue(Double.parseDouble(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("  >> Lỗi: Thuế phải là số!");
            } catch (IllegalArgumentException e) {
                System.out.println("  >> Lỗi: " + e.getMessage());
            }
        }
    }

    // Tuần 9, Tuần 11
    @Override
    public double tinhThanhTien() {
        thanhTien = getSoLuong() * getDonGia() + thue;
        return thanhTien;
    }

    @Override
    public String toString() {
        return String.format("[STK] %s | Thuế: %-10.2f | Thành tiền: %.2f",
                super.toString(), thue, tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return "STK;" + getMaSach() + ";" + getNgayNhap() + ";" + getDonGia() + ";"
                + getSoLuong() + ";" + getNhaXuatBan() + ";" + getNamXuatBan() + ";" + thue;
    }
}