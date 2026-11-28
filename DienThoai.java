public abstract class DienThoai {
    private String maDienThoai;
    private String tenDienThoai;
    private String hangSanXuat;
    private double giaBan;
    private int dungLuongPin;

    public DienThoai() {
    }

    public DienThoai(String maDienThoai, String tenDienThoai, String hangSanXuat, double giaBan, int dungLuongPin) {
        this.maDienThoai = maDienThoai;
        this.tenDienThoai = tenDienThoai;
        this.hangSanXuat = hangSanXuat;
        setGiaBan(giaBan);
        setDungLuongPin(dungLuongPin);
    }

    public String getMaDienThoai() {
        return maDienThoai;
    }

    public void setMaDienThoai(String maDienThoai) {
        this.maDienThoai = maDienThoai;
    }

    public String getTenDienThoai() {
        return tenDienThoai;
    }

    public void setTenDienThoai(String tenDienThoai) {
        this.tenDienThoai = tenDienThoai;
    }

    public String getHangSanXuat() {
        return hangSanXuat;
    }

    public void setHangSanXuat(String hangSanXuat) {
        this.hangSanXuat = hangSanXuat;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        if (giaBan >= 0) {
            this.giaBan = giaBan;
        } else {
            System.out.println("Giá bán không hợp lệ!");
        }
    }

    public int getDungLuongPin() {
        return dungLuongPin;
    }

    public void setDungLuongPin(int dungLuongPin) {
        if (dungLuongPin > 0) {
            this.dungLuongPin = dungLuongPin;
        }
    }

    public void goiDien(String soDienThoai) {
        System.out.println(tenDienThoai + " đang gọi tới số: " + soDienThoai);
    }

    public abstract double tinhGiaSauThue();

    public void hienThiThongTin() {
        System.out.printf("Mã: %s | Tên: %s | Hãng: %s | Pin: %dmAh | Giá gốc: %.0f VNĐ\n",
                maDienThoai, tenDienThoai, hangSanXuat, dungLuongPin, giaBan);
    }
}