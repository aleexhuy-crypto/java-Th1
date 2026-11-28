# Hệ Thống Quản Lý Điện Thoại (Java OOP)

Dự án ứng dụng ngôn ngữ lập trình **Java** để mô phỏng hệ thống quản lý các dòng điện thoại, áp dụng trọn vẹn 4 tính chất cốt lõi của Lập trình hướng đối tượng (**OOP**): Đóng gói, Kế thừa, Trừu tượng và Đa hình.

---

## Tính năng và Kiến trúc OOP

* **Tính Trừu tượng (Abstraction):** Xây dựng lớp cha `DienThoai` (`abstract class`) làm khuôn mẫu chuẩn cho mọi thiết bị, định nghĩa sẵn các hành vi cơ bản và phương thức trừu tượng `tinhGiaSauThue()`.
* **Tính Đóng gói (Encapsulation):** Toàn bộ thuộc tính được bảo vệ ở phạm vi `private`, truy xuất và kiểm soát dữ liệu đầu vào thông qua hệ thống phương thức `Getter` và `Setter`.
* **Tính Kế thừa (Inheritance):** Tái sử dụng mã nguồn từ lớp cha `DienThoai` để phát triển 2 phân khúc thiết bị chuyên biệt:
  * `DienThoaiThongMinh`: Bổ sung thông số hệ điều hành, RAM, bộ nhớ trong và chức năng cài đặt ứng dụng.
  * `DienThoaiPhoThong`: Bổ sung thông số bàn phím, hỗ trợ 2 SIM và chức năng bật đèn pin.
* **Tính Đa hình (Polymorphism):** Quản lý đồng nhất các dòng điện thoại khác nhau trong cùng một danh sách `List<DienThoai>`, tự động áp dụng mức tính thuế (10% cho Smartphone, 5% cho điện thoại phổ thông) và định dạng hiển thị riêng cho từng đối tượng.

---

## Cấu trúc thư mục

```text
├── DienThoai.java              # Lớp cha trừu tượng định nghĩa thuộc tính và phương thức chung
├── DienThoaiThongMinh.java     # Lớp con kế thừa DienThoai (Smartphone)
├── DienThoaiPhoThong.java      # Lớp con kế thừa DienThoai (Feature Phone)
├── QuanLyDienThoai.java        # Lớp chứa hàm main() khởi tạo dữ liệu và chạy kiểm thử
└── README.md                   # Tài liệu mô tả dự án
