import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.NoSuchElementException;

public class DSSach {
    private ArrayList<Sach> danhSach;

    public DSSach() {
        this.danhSach = new ArrayList<>();
    }

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    // Thêm sách (kiểm tra null và trùng mã)
    public void themSach(Sach sach) {
        if (sach == null) {
            throw new IllegalArgumentException("Sách thêm vào không được null.");
        }
        if (timTheoMaInternal(sach.getMaSach()) != null) {
            throw new IllegalArgumentException("Mã sách '" + sach.getMaSach() + "' đã tồn tại.");
        }
        danhSach.add(sach);
    }

    private Sach timTheoMaInternal(String maSach) {
        if (maSach == null) {
            return null;
        }
        String ma = maSach.trim();
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        return null;
    }

    // Tìm sách theo mã (ném ngoại lệ nếu không tìm thấy)
    public Sach timSachTheoMa(String maSach) {
        Sach kq = timTheoMaInternal(maSach);
        if (kq == null) {
            throw new NoSuchElementException("Không tìm thấy sách có mã: " + maSach);
        }
        return kq;
    }

    // Tìm sách theo tên (gần đúng, không phân biệt hoa thường)
    public ArrayList<Sach> timSachTheoTen(String tuKhoa) {
        ArrayList<Sach> ketQua = new ArrayList<>();
        if (tuKhoa == null || tuKhoa.trim().isEmpty()) {
            return ketQua;
        }
        String key = tuKhoa.trim().toLowerCase();
        for (Sach s : danhSach) {
            if (s.getTenSach().toLowerCase().contains(key)) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    // Sửa sách theo mã (thay thế bằng đối tượng sách mới cùng mã)
    public void suaSach(String maSach, Sach sachMoi) {
        Sach cu = timSachTheoMa(maSach);
        int index = danhSach.indexOf(cu);
        if (!cu.getMaSach().equalsIgnoreCase(sachMoi.getMaSach())
                && timTheoMaInternal(sachMoi.getMaSach()) != null) {
            throw new IllegalArgumentException("Mã sách mới '" + sachMoi.getMaSach() + "' đã tồn tại.");
        }
        danhSach.set(index, sachMoi);
    }

    // Xóa sách theo mã
    public void xoaSach(String maSach) {
        Sach sach = timSachTheoMa(maSach);
        danhSach.remove(sach);
    }

    // Hiển thị toàn bộ danh sách bằng đa hình
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách sách đang trống.");
            return;
        }
        System.out.println("===== DANH SÁCH SÁCH (" + danhSach.size() + " cuốn) =====");
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }
    }

    // Thống kê tổng tiền sách giáo khoa
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Thống kê tổng tiền sách tham khảo
    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Thống kê tổng tiền tất cả sách
    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    // Tính trung bình đơn giá sách tham khảo
    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new IllegalStateException("Không có sách tham khảo nào để tính trung bình đơn giá.");
        }
        return tongDonGia / dem;
    }

    // Xuất sách giáo khoa theo nhà xuất bản
    public ArrayList<SachGiaoKhoa> xuatSGKTheoNhaXuatBan(String nhaXuatBan) {
        ArrayList<SachGiaoKhoa> ketQua = new ArrayList<>();
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            return ketQua;
        }
        String nxb = nhaXuatBan.trim();
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                ketQua.add((SachGiaoKhoa) s);
            }
        }
        return ketQua;
    }

    // Bổ sung hợp lí: sắp xếp theo đơn giá tăng dần
    public void sapXepTheoDonGiaTangDan() {
        danhSach.sort(Comparator.comparingDouble(Sach::getDonGia));
    }

    // Ghi dữ liệu vào file SACH.TXT bằng FileWriter và BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        try (FileWriter fw = new FileWriter(tenFile);
             BufferedWriter bw = new BufferedWriter(fw)) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // Đọc dữ liệu từ file SACH.TXT bằng FileReader và BufferedReader + kiểm tra dữ liệu từng dòng
    public int docFile(String tenFile) throws IOException {
        ArrayList<Sach> dsTam = new ArrayList<>();
        int soDongLoi = 0;
        int soDong = 0;

        try (FileReader fr = new FileReader(tenFile);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length != 9) {
                    System.out.println("Bỏ qua dòng " + soDong + ": sai số lượng trường dữ liệu.");
                    soDongLoi++;
                    continue;
                }
                try {
                    String loai = parts[0].trim().toUpperCase();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String tacGia = parts[3].trim();
                    int namXB = Integer.parseInt(parts[4].trim());
                    String nxb = parts[5].trim();
                    double donGia = Double.parseDouble(parts[6].trim());
                    int soLuong = Integer.parseInt(parts[7].trim());
                    String thuocTinhRieng = parts[8].trim();

                    // Kiểm tra trùng mã trong file đang đọc
                    boolean trungMa = false;
                    for (Sach existing : dsTam) {
                        if (existing.getMaSach().equalsIgnoreCase(ma)) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        System.out.println("Bỏ qua dòng " + soDong + ": trùng mã sách '" + ma + "'.");
                        soDongLoi++;
                        continue;
                    }

                    if (loai.equals("SGK")) {
                        dsTam.add(new SachGiaoKhoa(ma, ten, tacGia, namXB, nxb, donGia, soLuong, thuocTinhRieng));
                    } else if (loai.equals("STK")) {
                        double thue = Double.parseDouble(thuocTinhRieng);
                        dsTam.add(new SachThamKhao(ma, ten, tacGia, namXB, nxb, donGia, soLuong, thue));
                    } else {
                        System.out.println("Bỏ qua dòng " + soDong + ": loại sách không hợp lệ (" + loai + ").");
                        soDongLoi++;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Bỏ qua dòng " + soDong + ": dữ liệu không hợp lệ (" + e.getMessage() + ").");
                    soDongLoi++;
                }
            }
        }

        this.danhSach = dsTam;
        if (soDongLoi > 0) {
            System.out.println("Hoàn tất đọc file. Số dòng bị bỏ qua do lỗi: " + soDongLoi);
        }
        return dsTam.size();
    }
}
