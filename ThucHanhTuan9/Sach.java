import java.util.Scanner;

// Tuần 9, Tuần 10
public abstract class Sach implements IThanhTien {
    private String maSach;
    private String ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    private int namXuatBan;
    protected double thanhTien;

    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong,
                String nhaXuatBan, int namXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        setDonGia(donGia);
        setSoLuong(soLuong);
        this.nhaXuatBan = nhaXuatBan;
        setNamXuatBan(namXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Đơn giá không được âm!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng không được âm!");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1900 đến 2026!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void nhap(Scanner sc) {
        System.out.print("  Nhập mã sách: ");
        this.maSach = sc.nextLine();
        System.out.print("  Nhập ngày nhập (dd/MM/yyyy): ");
        this.ngayNhap = sc.nextLine();

        while (true) {
            try {
                System.out.print("  Nhập năm xuất bản (1900-2026): ");
                setNamXuatBan(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("  >> Lỗi: Năm xuất bản phải là số nguyên!");
            } catch (IllegalArgumentException e) {
                System.out.println("  >> Lỗi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("  Nhập số lượng (>= 0): ");
                setSoLuong(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("  >> Lỗi: Số lượng phải là số nguyên!");
            } catch (IllegalArgumentException e) {
                System.out.println("  >> Lỗi: " + e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("  Nhập đơn giá (>= 0): ");
                setDonGia(Double.parseDouble(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("  >> Lỗi: Đơn giá phải là số!");
            } catch (IllegalArgumentException e) {
                System.out.println("  >> Lỗi: " + e.getMessage());
            }
        }

        System.out.print("  Nhập nhà xuất bản: ");
        this.nhaXuatBan = sc.nextLine();
    }

    public void xuat() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return String.format("Mã: %-6s | Ngày nhập: %-10s | NXB: %-12s | Năm: %d | SL: %-4d | ĐG: %-10.2f",
                maSach, ngayNhap, nhaXuatBan, namXuatBan, soLuong, donGia);
    }

    public abstract String toFileString();

    // Tuần 10, Tuần 11
    @Override
    public abstract double tinhThanhTien();
}