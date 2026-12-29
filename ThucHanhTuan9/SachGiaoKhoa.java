import java.util.Scanner;

// Tuần 9, Tuần 10
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, int namXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu")) {
            throw new IllegalArgumentException("Tình trạng chỉ được nhập 'moi' hoặc 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        while (true) {
            try {
                System.out.print("  Nhập tình trạng (moi/cu): ");
                setTinhTrang(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  >> Lỗi: " + e.getMessage());
            }
        }
    }

    // Tuần 9, Tuần 11
    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            thanhTien = getSoLuong() * getDonGia();
        } else {
            thanhTien = getSoLuong() * getDonGia() * 0.5;
        }
        return thanhTien;
    }

    @Override
    public String toString() {
        return String.format("[SGK] %s | Tình trạng: %-3s | Thành tiền: %.2f",
                super.toString(), tinhTrang, tinhThanhTien());
    }

    @Override
    public String toFileString() {
        return "SGK;" + getMaSach() + ";" + getNgayNhap() + ";" + getDonGia() + ";"
                + getSoLuong() + ";" + getNhaXuatBan() + ";" + getNamXuatBan() + ";" + tinhTrang;
    }
}