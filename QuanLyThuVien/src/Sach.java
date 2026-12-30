import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private String nhaXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String tacGia, int namXuatBan,
                String nhaXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setNhaXuatBan(nhaXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sách không được để trống.");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sách không được để trống.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        if (tacGia == null || tacGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Tác giả không được để trống.");
        }
        this.tacGia = tacGia.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1000 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException(
                    "Năm xuất bản không hợp lệ (phải từ 1000 đến " + namHienTai + ").");
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà xuất bản không được để trống.");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Đơn giá phải lớn hơn 0.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        this.soLuong = soLuong;
    }

    public abstract String getLoaiSach();

    public abstract String toFileString();

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return String.format(
                "Mã: %s | Tên: %s | Tác giả: %s | Năm XB: %d | NXB: %s | Đơn giá: %,.0f | SL: %d",
                maSach, tenSach, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong
        );
    }
}
