import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DSSach dsSach = new DSSach();
        themDuLieuMau(dsSach);

        int luaChon = -1;
        do {
            inMenu();
            try {
                System.out.print("Chọn chức năng (0-11): ");
                luaChon = Integer.parseInt(sc.nextLine().trim());

                switch (luaChon) {
                    case 1:
                        themSachTuBanPhim(dsSach);
                        break;
                    case 2:
                        dsSach.hienThiTatCa();
                        break;
                    case 3:
                        suaSachTheoMa(dsSach);
                        break;
                    case 4:
                        xoaSachTheoMa(dsSach);
                        break;
                    case 5:
                        timSachTheoMa(dsSach);
                        break;
                    case 6:
                        timSachTheoTen(dsSach);
                        break;
                    case 7:
                        thongKeTongTien(dsSach);
                        break;
                    case 8:
                        tinhTrungBinhDonGiaSTK(dsSach);
                        break;
                    case 9:
                        xuatSGKTheoNXB(dsSach);
                        break;
                    case 10:
                        ghiDuLieuRaFile(dsSach);
                        break;
                    case 11:
                        docDuLieuTuFile(dsSach);
                        break;
                    case 0:
                        System.out.println("Đã thoát chương trình Quản lý thư viện.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 0 đến 11.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập liệu: Vui lòng nhập số hợp lệ.");
            } catch (IllegalArgumentException | NoSuchElementException | IllegalStateException e) {
                System.out.println("Lỗi: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Đã xảy ra lỗi không mong muốn: " + e.getMessage());
            }
            System.out.println();
        } while (luaChon != 0);
    }

    private static void inMenu() {
        System.out.println("========= QUẢN LÝ THƯ VIỆN (OOP JAVA) =========");
        System.out.println("1. Thêm sách mới (Sách giáo khoa / Sách tham khảo)");
        System.out.println("2. Hiển thị danh sách sách");
        System.out.println("3. Sửa thông tin sách theo mã");
        System.out.println("4. Xóa sách theo mã");
        System.out.println("5. Tìm sách theo mã");
        System.out.println("6. Tìm sách theo tên");
        System.out.println("7. Thống kê tổng tiền từng loại và tất cả sách");
        System.out.println("8. Tính trung bình đơn giá sách tham khảo");
        System.out.println("9. Xuất sách giáo khoa theo nhà xuất bản");
        System.out.println("10. Ghi danh sách sách vào file " + FILE_NAME);
        System.out.println("11. Đọc danh sách sách từ file " + FILE_NAME);
        System.out.println("0. Thoát");
        System.out.println("===============================================");
    }

    private static void themDuLieuMau(DSSach dsSach) {
        dsSach.themSach(new SachGiaoKhoa("SGK01", "Toán 10", "Bộ GD&ĐT", 2023, "GD", 25000, 10, "mới"));
        dsSach.themSach(new SachGiaoKhoa("SGK02", "Vật Lý 11", "Bộ GD&ĐT", 2022, "GD", 22000, 8, "cũ"));
        dsSach.themSach(new SachThamKhao("STK01", "Lập Trình Java OOP", "Nguyễn Văn A", 2024, "Khoa Học", 120000, 5, 15000));
        dsSach.themSach(new SachThamKhao("STK02", "Cấu Trúc Dữ Liệu", "Trần Thị B", 2023, "Kỹ Thuật", 150000, 4, 20000));
    }

    private static Sach nhapThongTinSach(String maCoDinh) {
        System.out.print("Chọn loại sách (1 - Sách giáo khoa, 2 - Sách tham khảo): ");
        int loai = Integer.parseInt(sc.nextLine().trim());
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loại sách chỉ được chọn 1 hoặc 2.");
        }

        String maSach = maCoDinh;
        if (maSach == null) {
            System.out.print("Nhập mã sách: ");
            maSach = sc.nextLine();
        }
        System.out.print("Nhập tên sách: ");
        String tenSach = sc.nextLine();
        System.out.print("Nhập tác giả: ");
        String tacGia = sc.nextLine();
        System.out.print("Nhập năm xuất bản: ");
        int namXuatBan = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhập nhà xuất bản: ");
        String nhaXuatBan = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        double donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Nhập số lượng: ");
        int soLuong = Integer.parseInt(sc.nextLine().trim());

        if (loai == 1) {
            System.out.print("Nhập tình trạng (mới/cũ): ");
            String tinhTrang = sc.nextLine();
            return new SachGiaoKhoa(maSach, tenSach, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong, tinhTrang);
        } else {
            System.out.print("Nhập thuế: ");
            double thue = Double.parseDouble(sc.nextLine().trim());
            return new SachThamKhao(maSach, tenSach, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong, thue);
        }
    }

    private static void themSachTuBanPhim(DSSach dsSach) {
        Sach sach = nhapThongTinSach(null);
        dsSach.themSach(sach);
        System.out.println("Thêm sách thành công!");
    }

    private static void suaSachTheoMa(DSSach dsSach) {
        System.out.print("Nhập mã sách cần sửa: ");
        String ma = sc.nextLine().trim();
        Sach hienTai = dsSach.timSachTheoMa(ma);
        System.out.println("Thông tin hiện tại: " + hienTai);
        System.out.println("Nhập thông tin mới:");
        Sach moi = nhapThongTinSach(hienTai.getMaSach());
        dsSach.suaSach(ma, moi);
        System.out.println("Cập nhật sách thành công!");
    }

    private static void xoaSachTheoMa(DSSach dsSach) {
        System.out.print("Nhập mã sách cần xóa: ");
        String ma = sc.nextLine().trim();
        dsSach.xoaSach(ma);
        System.out.println("Xóa sách thành công!");
    }

    private static void timSachTheoMa(DSSach dsSach) {
        System.out.print("Nhập mã sách cần tìm: ");
        String ma = sc.nextLine().trim();
        Sach kq = dsSach.timSachTheoMa(ma);
        System.out.println("Kết quả tìm thấy:\n" + kq);
    }

    private static void timSachTheoTen(DSSach dsSach) {
        System.out.print("Nhập từ khóa tên sách: ");
        String tuKhoa = sc.nextLine();
        ArrayList<Sach> ketQua = dsSach.timSachTheoTen(tuKhoa);
        if (ketQua.isEmpty()) {
            System.out.println("Không tìm thấy sách nào phù hợp.");
            return;
        }
        System.out.println("Tìm thấy " + ketQua.size() + " sách:");
        for (Sach s : ketQua) {
            System.out.println("- " + s);
        }
    }

    private static void thongKeTongTien(DSSach dsSach) {
        System.out.printf("Tổng tiền Sách giáo khoa: %,.0f VNĐ%n", dsSach.tinhTongTienSGK());
        System.out.printf("Tổng tiền Sách tham khảo: %,.0f VNĐ%n", dsSach.tinhTongTienSTK());
        System.out.printf("Tổng tiền tất cả sách:    %,.0f VNĐ%n", dsSach.tinhTongTienTatCa());
    }

    private static void tinhTrungBinhDonGiaSTK(DSSach dsSach) {
        System.out.printf("Trung bình đơn giá sách tham khảo: %,.0f VNĐ%n", dsSach.tinhTrungBinhDonGiaSTK());
    }

    private static void xuatSGKTheoNXB(DSSach dsSach) {
        System.out.print("Nhập tên nhà xuất bản cần tìm: ");
        String nxb = sc.nextLine();
        ArrayList<SachGiaoKhoa> ketQua = dsSach.xuatSGKTheoNhaXuatBan(nxb);
        if (ketQua.isEmpty()) {
            System.out.println("Không có sách giáo khoa nào thuộc NXB: " + nxb);
            return;
        }
        System.out.println("Sách giáo khoa của NXB '" + nxb + "':");
        for (SachGiaoKhoa sgk : ketQua) {
            System.out.println("- " + sgk);
        }
    }

    private static void ghiDuLieuRaFile(DSSach dsSach) {
        try {
            dsSach.ghiFile(FILE_NAME);
            System.out.println("Ghi dữ liệu thành công vào file " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    private static void docDuLieuTuFile(DSSach dsSach) {
        try {
            int soLuong = dsSach.docFile(FILE_NAME);
            System.out.println("Đọc dữ liệu thành công! Tổng số sách hợp lệ: " + soLuong);
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
        }
    }
}
