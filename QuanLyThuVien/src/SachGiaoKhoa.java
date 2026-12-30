public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "mới" hoặc "cũ"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia, int namXuatBan,
                        String nhaXuatBan, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
            throw new IllegalArgumentException("Tình trạng sách giáo khoa không được để trống.");
        }
        String tt = tinhTrang.trim().toLowerCase();
        if (!tt.equals("mới") && !tt.equals("moi") && !tt.equals("cũ") && !tt.equals("cu")) {
            throw new IllegalArgumentException("Tình trạng chỉ nhận giá trị 'mới' hoặc 'cũ'.");
        }
        this.tinhTrang = (tt.equals("mới") || tt.equals("moi")) ? "mới" : "cũ";
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equals("mới")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return String.join(";",
                getLoaiSach(),
                getMaSach(),
                getTenSach(),
                getTacGia(),
                String.valueOf(getNamXuatBan()),
                getNhaXuatBan(),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                tinhTrang
        );
    }

    @Override
    public String toString() {
        return String.format("[SGK] %s | Tình trạng: %s | Thành tiền: %,.0f VNĐ",
                super.toString(), tinhTrang, tinhThanhTien());
    }
}
