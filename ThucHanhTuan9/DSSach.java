import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// Tuần 10, Tuần 11
public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public ArrayList<Sach> getDs() {
        return ds;
    }

    private boolean tonTaiMa(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return true;
            }
        }
        return false;
    }

    // Tuần 11 - Yêu cầu 2
    public void themSach(Sach s) {
        if (tonTaiMa(s.getMaSach())) {
            throw new IllegalArgumentException("Mã sách '" + s.getMaSach() + "' đã tồn tại!");
        }
        ds.add(s);
    }

    // Tuần 11 - Yêu cầu 2
    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong,
                         String nhaXuatBan, int namXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan, thue);
        themSach(stk);
    }

    // Tuần 11 - Yêu cầu 2
    public void themSach(String maSach, String ngayNhap, double donGia, int soLuong,
                         String nhaXuatBan, int namXuatBan, String tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan, tinhTrangMoiCu);
        themSach(sgk);
    }

    // Tuần 9
    public void xuatDanhSach() {
        if (ds.isEmpty()) {
            System.out.println(">> Danh sách sách đang trống!");
            return;
        }
        System.out.println("\n===== DANH SÁCH SÁCH TRONG THƯ VIỆN =====");
        for (Sach s : ds) {
            s.xuat();
        }
    }

    // Tuần 10
    public Sach timTheoMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        return null;
    }

    // Tuần 10
    public void xoaSach(String ma) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            throw new IllegalArgumentException("Không tìm thấy sách có mã '" + ma + "' để xóa!");
        }
        ds.remove(s);
        System.out.println(">> Đã xóa thành công sách có mã: " + ma);
    }

    // Tuần 10
    public void capNhatSach(String ma, Scanner sc) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            throw new IllegalArgumentException("Không tìm thấy sách có mã '" + ma + "' để cập nhật!");
        }
        System.out.println("--- Nhập lại thông tin mới cho sách mã [" + ma + "] ---");
        s.nhap(sc);
        System.out.println(">> Cập nhật thông tin sách thành công!");
    }

    // Tuần 9
    public void tinhTBCDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem > 0) {
            System.out.printf(">> Trung bình cộng đơn giá Sách tham khảo: %.2f VNĐ\n", (tongDonGia / dem));
        } else {
            System.out.println(">> Không có Sách tham khảo trong danh sách!");
        }
    }

    // Tuần 9
    public void xuatSGKTheoNXB(String nxb) {
        boolean co = false;
        System.out.println("\n--- SÁCH GIÁO KHOA CỦA NXB: " + nxb + " ---");
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.xuat();
                co = true;
            }
        }
        if (!co) {
            System.out.println(">> Không tìm thấy Sách giáo khoa nào của NXB " + nxb);
        }
    }

    // Tuần 9, Tuần 10, Tuần 11 - Yêu cầu 3
    public void thongKeVaTongTien() {
        int soSGK = 0, tongSL_SGK = 0;
        double tongTienSGK = 0;

        int soSTK = 0, tongSL_STK = 0;
        double tongTienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                soSGK++;
                tongSL_SGK += s.getSoLuong();
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                soSTK++;
                tongSL_STK += s.getSoLuong();
                tongTienSTK += s.tinhThanhTien();
            }
        }

        double tongTatCa = tongTienSGK + tongTienSTK;
        System.out.println("\n===== THỐNG KÊ & TỔNG TIỀN SÁCH =====");
        System.out.printf("1. Sách Giáo Khoa : %d đầu sách | Tổng SL: %d | Tổng tiền: %.2f VNĐ\n",
                soSGK, tongSL_SGK, tongTienSGK);
        System.out.printf("2. Sách Tham Khảo : %d đầu sách | Tổng SL: %d | Tổng tiền: %.2f VNĐ\n",
                soSTK, tongSL_STK, tongTienSTK);
        System.out.printf(">> TỔNG TIỀN TẤT CẢ SÁCH TRONG THƯ VIỆN: %.2f VNĐ\n", tongTatCa);
    }

    public void ghiFile(String tenFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
            System.out.println(">> Đã ghi thành công " + ds.size() + " cuốn sách vào file " + tenFile);
        } catch (IOException e) {
            System.out.println(">> Lỗi khi ghi file: " + e.getMessage());
        }
    }

    public void docFile(String tenFile) {
        ds.clear();
        int dongLoi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    String[] p = line.split(";");
                    String loai = p[0];
                    String ma = p[1];
                    String ngayNhap = p[2];
                    double donGia = Double.parseDouble(p[3]);
                    int soLuong = Integer.parseInt(p[4]);
                    String nxb = p[5];
                    int namXB = Integer.parseInt(p[6]);

                    if (loai.equalsIgnoreCase("SGK")) {
                        String tinhTrang = p[7];
                        themSach(ma, ngayNhap, donGia, soLuong, nxb, namXB, tinhTrang);
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[7]);
                        themSach(ma, ngayNhap, donGia, soLuong, nxb, namXB, thue);
                    }
                } catch (Exception e) {
                    dongLoi++;
                }
            }
            System.out.println(">> Đã đọc xong file " + tenFile + " | Số sách hợp lệ: " + ds.size() + " | Dòng lỗi bỏ qua: " + dongLoi);
        } catch (IOException e) {
            System.out.println(">> Lỗi khi đọc file: " + e.getMessage());
        }
    }
}