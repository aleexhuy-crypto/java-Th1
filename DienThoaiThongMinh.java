public class DienThoaiThongMinh extends DienThoai {
    private String heDieuHanh;
    private int dungLuongRAM;
    private int boNhoTrong;

    public DienThoaiThongMinh() {
        super();
    }

    public DienThoaiThongMinh(String maDienThoai, String tenDienThoai, String hangSanXuat, double giaBan,
                              int dungLuongPin, String heDieuHanh, int dungLuongRAM, int boNhoTrong) {
        super(maDienThoai, tenDienThoai, hangSanXuat, giaBan, dungLuongPin);
        this.heDieuHanh = heDieuHanh;
        this.dungLuongRAM = dungLuongRAM;
        this.boNhoTrong = boNhoTrong;
    }

    public String getHeDieuHanh() {
        return heDieuHanh;
    }

    public void setHeDieuHanh(String heDieuHanh) {
        this.heDieuHanh = heDieuHanh;
    }

    public int getDungLuongRAM() {
        return dungLuongRAM;
    }

    public void setDungLuongRAM(int dungLuongRAM) {
        this.dungLuongRAM = dungLuongRAM;
    }

    public int getBoNhoTrong() {
        return boNhoTrong;
    }

    public void setBoNhoTrong(int boNhoTrong) {
        this.boNhoTrong = boNhoTrong;
    }

    public void caiDatUngDung(String tenApp) {
        System.out.println("Đang cài đặt " + tenApp + " trên " + heDieuHanh);
    }

    @Override
    public double tinhGiaSauThue() {
        return getGiaBan() * 1.10;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf("   -> HĐH: %s | RAM: %dGB | ROM: %dGB | Giá sau thuế: %.0f VNĐ\n",
                heDieuHanh, dungLuongRAM, boNhoTrong, tinhGiaSauThue());
    }
}