import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
        } catch (Exception e) {
        }

        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        String tenFile = "SACH.TXT";
        int chon = -1;

        do {
            System.out.println("\n========== QUẢN LÝ THƯ VIỆN SÁCH ==========");
            System.out.println("1. Thêm sách giáo khoa");
            System.out.println("2. Thêm sách tham khảo");
            System.out.println("3. Thêm sách bằng đối tượng tạo sẵn");
            System.out.println("4. Xuất toàn bộ danh sách sách");
            System.out.println("5. Tìm kiếm sách theo mã");
            System.out.println("6. Xóa sách theo mã");
            System.out.println("7. Cập nhật thông tin sách theo mã");
            System.out.println("8. Thống kê theo loại & Tổng tiền tất cả sách");
            System.out.println("9. Tính trung bình cộng đơn giá Sách tham khảo");
            System.out.println("10. Xuất Sách giáo khoa theo nhà xuất bản X");
            System.out.println("11. Ghi danh sách sách ra file SACH.TXT");
            System.out.println("12. Đọc danh sách sách từ file SACH.TXT");
            System.out.println("0. Thoát chương trình");
            System.out.print("Mời bạn chọn chức năng (0-12): ");

            try {
                chon = Integer.parseInt(sc.nextLine());
                switch (chon) {
                    // Tuần 11 - Yêu cầu 2
                    case 1: {
                        System.out.println("--- Thêm Sách Giáo Khoa ---");
                        System.out.print("  Mã sách: "); String ma = sc.nextLine();
                        System.out.print("  Ngày nhập (dd/MM/yyyy): "); String ngay = sc.nextLine();
                        System.out.print("  Năm xuất bản: "); int nam = Integer.parseInt(sc.nextLine());
                        System.out.print("  Số lượng: "); int sl = Integer.parseInt(sc.nextLine());
                        System.out.print("  Đơn giá: "); double dg = Double.parseDouble(sc.nextLine());
                        System.out.print("  Nhà xuất bản: "); String nxb = sc.nextLine();
                        System.out.print("  Tình trạng (moi/cu): "); String tt = sc.nextLine();
                        dsSach.themSach(ma, ngay, dg, sl, nxb, nam, tt);
                        System.out.println(">> Đã thêm Sách giáo khoa thành công!");
                        break;
                    }
                    // Tuần 11 - Yêu cầu 2
                    case 2: {
                        System.out.println("--- Thêm Sách Tham Khảo ---");
                        System.out.print("  Mã sách: "); String ma = sc.nextLine();
                        System.out.print("  Ngày nhập (dd/MM/yyyy): "); String ngay = sc.nextLine();
                        System.out.print("  Năm xuất bản: "); int nam = Integer.parseInt(sc.nextLine());
                        System.out.print("  Số lượng: "); int sl = Integer.parseInt(sc.nextLine());
                        System.out.print("  Đơn giá: "); double dg = Double.parseDouble(sc.nextLine());
                        System.out.print("  Nhà xuất bản: "); String nxb = sc.nextLine();
                        System.out.print("  Thuế: "); double thue = Double.parseDouble(sc.nextLine());
                        dsSach.themSach(ma, ngay, dg, sl, nxb, nam, thue);
                        System.out.println(">> Đã thêm Sách tham khảo thành công!");
                        break;
                    }
                    // Tuần 9, Tuần 11 - Yêu cầu 2
                    case 3: {
                        System.out.print("Chọn loại sách (1: Giáo khoa, 2: Tham khảo): ");
                        int loai = Integer.parseInt(sc.nextLine());
                        Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
                        s.nhap(sc);
                        dsSach.themSach(s);
                        System.out.println(">> Đã thêm sách thành công!");
                        break;
                    }
                    // Tuần 9
                    case 4:
                        dsSach.xuatDanhSach();
                        break;
                    // Tuần 10
                    case 5: {
                        System.out.print("Nhập mã sách cần tìm: ");
                        Sach tim = dsSach.timTheoMa(sc.nextLine());
                        if (tim != null) {
                            tim.xuat();
                        } else {
                            System.out.println(">> Không tìm thấy sách!");
                        }
                        break;
                    }
                    // Tuần 10
                    case 6:
                        System.out.print("Nhập mã sách cần xóa: ");
                        dsSach.xoaSach(sc.nextLine());
                        break;
                    // Tuần 10
                    case 7:
                        System.out.print("Nhập mã sách cần cập nhật: ");
                        dsSach.capNhatSach(sc.nextLine(), sc);
                        break;
                    // Tuần 9, Tuần 10, Tuần 11 - Yêu cầu 3
                    case 8:
                        dsSach.thongKeVaTongTien();
                        break;
                    // Tuần 9
                    case 9:
                        dsSach.tinhTBCDonGiaSTK();
                        break;
                    // Tuần 9
                    case 10:
                        System.out.print("Nhập tên Nhà xuất bản cần tìm: ");
                        dsSach.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 11:
                        dsSach.ghiFile(tenFile);
                        break;
                    case 12:
                        dsSach.docFile(tenFile);
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình. Tạm biệt!");
                        break;
                    default:
                        System.out.println(">> Lựa chọn không hợp lệ!");
                }
            } catch (NumberFormatException e) {
                System.out.println(">> Lỗi: Vui lòng nhập đúng định dạng số!");
            } catch (IllegalArgumentException e) {
                System.out.println(">> Lỗi dữ liệu: " + e.getMessage());
            }
        } while (chon != 0);
    }
}