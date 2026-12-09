import java.util.ArrayList;

public class TinhTongTienSach {
    private ArrayList<Sach> dsSach;

    public TinhTongTienSach() {
        this.dsSach = new ArrayList<>();
    }

    public TinhTongTienSach(ArrayList<Sach> dsSach) {
        this.dsSach = dsSach;
    }

    public void setDsSach(ArrayList<Sach> dsSach) {
        this.dsSach = dsSach;
    }

    // Tính tổng thành tiền Sách giáo khoa
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tính tổng thành tiền Sách tham khảo
    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tính tổng thành tiền của tất cả các loại sách
    public double tinhTongTatCaSach() {
        double tong = 0;
        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void xuatTongTien() {
        System.out.println("Tổng thành tiền Sách giáo khoa: " + tinhTongTienSGK());
        System.out.println("Tổng thành tiền Sách tham khảo: " + tinhTongTienSTK());
        System.out.println("Tổng thành tiền toàn bộ sách:   " + tinhTongTatCaSach());
    }
}