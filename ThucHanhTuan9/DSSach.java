import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // 1. Thêm mới
    public void themMoi() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chọn loại sách thêm mới (1: Sách giáo khoa, 2: Sách tham khảo): ");
        int loai = sc.nextInt();
        sc.nextLine();

        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else {
            s = new SachThamKhao();
        }
        s.nhap();

        for (Sach item : ds) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                System.out.println("Mã sách đã tồn tại! Không thể thêm.");
                return;
            }
        }
        ds.add(s);
        System.out.println("Thêm sách thành công!");
    }

    // 2. Xóa
    public void xoaSach() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sách cần xóa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma)) {
                ds.remove(i);
                System.out.println("Đã xóa sách có mã: " + ma);
                return;
            }
        }
        System.out.println("Không tìm thấy mã sách cần xóa!");
    }

    // 3. Cập nhật
    public void capNhatSach() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sách cần cập nhật: ");
        String ma = sc.nextLine();

        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                System.out.println("Nhập lại thông tin mới cho sách:");
                s.nhap();
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy mã sách cần cập nhật!");
    }

    // 4. Thống kê theo loại sách (giáo khoa và tham khảo)
    public void thongKeTheoLoai() {
        int soDauSachSGK = 0, tongSoLuongSGK = 0;
        double tongTienSGK = 0;

        int soDauSachSTK = 0, tongSoLuongSTK = 0;
        double tongTienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                soDauSachSGK++;
                tongSoLuongSGK += s.getSoLuong();
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                soDauSachSTK++;
                tongSoLuongSTK += s.getSoLuong();
                tongTienSTK += s.tinhThanhTien();
            }
        }

        System.out.println("\nTHỐNG KÊ THEO LOẠI SÁCH");
        
        System.out.println("1. Sách Giáo Khoa:");
        System.out.println("   - Số đầu sách: " + soDauSachSGK);
        System.out.println("   - Tổng số lượng cuốn: " + tongSoLuongSGK);
        System.out.println("   - Tổng thành tiền: " + tongTienSGK);

        System.out.println("2. Sách Tham Khảo:");
        System.out.println("   - Số đầu sách: " + soDauSachSTK);
        System.out.println("   - Tổng số lượng cuốn: " + tongSoLuongSTK);
        System.out.println("   - Tổng thành tiền: " + tongTienSTK);
    }
    // Tính tổng tiền sách
    public ArrayList<Sach> getDs() {
        return ds;
    }
}