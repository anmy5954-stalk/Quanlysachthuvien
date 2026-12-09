import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    private ArrayList<Sach> dsSach = new ArrayList<>();

    public void nhapDanhSach() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sách: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhập sách thứ " + (i + 1) + ":");
            System.out.print("Chọn loại (1: Sách giáo khoa, 2: Sách tham khảo): ");
            int chon = sc.nextInt();

            Sach s;
            if (chon == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhap();
            dsSach.add(s);
        }
    }

    public void xuatDanhSach() {
        System.out.println("\nDANH SÁCH SÁCH");
        for (Sach s : dsSach) {
            s.xuat();
        }
    }

    public void tinhTongThanhTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.println("\nTổng thành tiền Sách giáo khoa: " + tongSGK);
        System.out.println("Tổng thành tiền Sách tham khảo: " + tongSTK);
    }

    public void tinhTBCDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem > 0) {
            System.out.println("Trung bình cộng đơn giá Sách tham khảo: " + (tongDonGia / dem));
        } else {
            System.out.println("Không có sách tham khảo!");
        }
    }

    public void xuatSGKTheoNXB() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nNhập nhà xuất bản cần tìm: ");
        String nxb = sc.nextLine();

        System.out.println(" Sách giáo khoa của NXB " + nxb );
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.xuat();
            }
        }
    }
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Test qlCu = new Test();
            DSSach dsMoi = new DSSach();
            int chon;

            do {
                System.out.println("-BAI THUC HANH TUAN 9");
                System.out.println("1. Nhập danh sách sách");
                System.out.println("2. Xuất danh sách sách");
                System.out.println("3. Tính tổng thành tiền từng loại");
                System.out.println("4. Tính trung bình cộng đơn giá Sách tham khảo");
                System.out.println("5. Xuất Sách giáo khoa theo nhà xuất bản");
                System.out.println("BAI THUC HANH TUAN 10");
                System.out.println("6. Thêm mới sách");
                System.out.println("7. Xóa sách");
                System.out.println("8. Cập nhật sách");
                System.out.println("9. Thống kê theo loại sách");
                System.out.println("10. Tính tổng thành tiền của từng loại sách và tất cả các loại sách");
                System.out.println("0. Thoát");
                System.out.print("Chọn chức năng: ");
                chon = sc.nextInt();

                switch (chon) {
                    case 1:
                        qlCu.nhapDanhSach();
                        break;
                    case 2:
                        qlCu.xuatDanhSach();
                        break;
                    case 3:
                        qlCu.tinhTongThanhTien();
                        break;
                    case 4:
                        qlCu.tinhTBCDonGiaSTK();
                        break;
                    case 5:
                        qlCu.xuatSGKTheoNXB();
                        break;
                    case 6:
                        dsMoi.themMoi();
                        break;
                    case 7:
                        dsMoi.xoaSach();
                        break;
                    case 8:
                        dsMoi.capNhatSach();
                        break;
                    case 9:
                        dsMoi.thongKeTheoLoai();
                        break;
                        case 10:
                        TinhTongTienSach TinhTien = new TinhTongTienSach(dsMoi.getDs());
                        TinhTien.xuatTongTien();
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (chon != 0);
        }

        public ArrayList<Sach> getDsSach() {
            return dsSach;
        }
        
    }