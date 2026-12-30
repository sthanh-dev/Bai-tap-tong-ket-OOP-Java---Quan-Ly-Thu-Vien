public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String tacGia, int namXuatBan,
                        String nhaXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thuế không được nhỏ hơn 0.");
        }
        this.thue = thue;
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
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
                String.valueOf(thue)
        );
    }

    @Override
    public String toString() {
        return String.format("[STK] %s | Thuế: %,.0f | Thành tiền: %,.0f VNĐ",
                super.toString(), thue, tinhThanhTien());
    }
}
