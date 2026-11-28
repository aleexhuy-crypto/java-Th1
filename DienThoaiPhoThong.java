public class DienThoaiPhoThong extends DienThoai {
    private String loaiBanPhim;
    private boolean hoTroHaiSim;

    public DienThoaiPhoThong() {
        super();
    }

    public DienThoaiPhoThong(String maDienThoai, String tenDienThoai, String hangSanXuat, double giaBan,
                             int dungLuongPin, String loaiBanPhim, boolean hoTroHaiSim) {
        super(maDienThoai, tenDienThoai, hangSanXuat, giaBan, dungLuongPin);
        this.loaiBanPhim = loaiBanPhim;
        this.hoTroHaiSim = hoTroHaiSim;
    }

    public String getLoaiBanPhim() {
        return loaiBanPhim;
    }

    public void setLoaiBanPhim(String loaiBanPhim) {
        this.loaiBanPhim = loaiBanPhim;
    }

    public boolean isHoTroHaiSim() {
        return hoTroHaiSim;
    }

    public void setHoTroHaiSim(boolean hoTroHaiSim) {
        this.hoTroHaiSim = hoTroHaiSim;
    }

    public void batDenPin() {
        System.out.println(getTenDienThoai() + ": Đã bật đèn pin.");
    }

    @Override
    public double tinhGiaSauThue() {
        return getGiaBan() * 1.05;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("   -> Bàn phím: %s | 2 SIM: %s | Giá sau thuế: %.0f VNĐ\n",
                loaiBanPhim, (hoTroHaiSim ? "Có" : "Không"), tinhGiaSauThue());
    }
}