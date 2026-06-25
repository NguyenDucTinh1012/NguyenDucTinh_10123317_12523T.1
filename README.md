Sinh viên thực hiện

Nguyễn Đức Tĩnh

MSSV: 10123317
Lớp: 12523T.1

Sitthideth Siliphan

MSSV: LHS092305
Lớp: 12523T.1
Giảng viên hướng dẫn

Bùi Đức Thọ

GIỚI THIỆU ĐỀ TÀI

Trong thời đại công nghệ số hiện nay, nhu cầu sử dụng các thiết bị điện tử như điện thoại thông minh, máy tính bảng, laptop, máy tính để bàn và các phụ kiện điện tử ngày càng gia tăng. Điều này kéo theo sự phát triển mạnh mẽ của các cửa hàng kinh doanh thiết bị điện tử.

Tuy nhiên, nhiều cửa hàng vẫn đang quản lý hoạt động kinh doanh bằng phương pháp thủ công như sổ sách hoặc bảng tính Excel. Phương pháp này tồn tại nhiều hạn chế như:

Khó quản lý số lượng lớn sản phẩm.
Dễ xảy ra sai sót khi nhập liệu.
Khó tìm kiếm thông tin khách hàng.
Khó quản lý nhân viên.
Khó kiểm soát tồn kho.
Tốn thời gian thống kê doanh thu.
Khó theo dõi lịch sử giao dịch.
Dễ thất thoát dữ liệu.

Xuất phát từ thực tế đó, nhóm đã xây dựng ứng dụng Quản lý cửa hàng điện tử trên nền tảng Android nhằm hỗ trợ chủ cửa hàng và nhân viên quản lý hiệu quả các hoạt động kinh doanh hằng ngày.

Ứng dụng được phát triển bằng ngôn ngữ Java, sử dụng SQLite để lưu trữ dữ liệu và áp dụng mô hình kiến trúc 3 lớp nhằm đảm bảo tính dễ bảo trì, dễ mở rộng và thuận tiện trong quá trình phát triển.

BÀI TOÁN

Một cửa hàng điện tử cần quản lý:

Danh mục sản phẩm.
Thương hiệu sản phẩm.
Thông tin sản phẩm.
Nhà cung cấp.
Khách hàng.
Nhân viên.
Tài khoản đăng nhập.
Hóa đơn nhập hàng.
Hóa đơn bán hàng.
Doanh thu cửa hàng.

Việc quản lý thủ công gây khó khăn trong quá trình vận hành, đặc biệt khi số lượng sản phẩm và giao dịch ngày càng tăng.

Do đó cần xây dựng một hệ thống quản lý trên Android cho phép lưu trữ dữ liệu tập trung, hỗ trợ tìm kiếm nhanh chóng, cập nhật dữ liệu chính xác và thống kê doanh thu hiệu quả.

MỤC TIÊU ĐỀ TÀI

Xây dựng ứng dụng Android hỗ trợ:

Quản lý tài khoản người dùng.
Quản lý nhân viên.
Quản lý khách hàng.
Quản lý nhà cung cấp.
Quản lý danh mục sản phẩm.
Quản lý thương hiệu.
Quản lý sản phẩm.
Quản lý hóa đơn nhập.
Quản lý hóa đơn bán.
Thống kê doanh thu.
Lưu trữ dữ liệu bằng SQLite.
Đảm bảo dữ liệu chính xác và an toàn.
Giao diện thân thiện và dễ sử dụng.
PHẠM VI HỆ THỐNG
Đối tượng sử dụng
Chủ cửa hàng
Nhân viên quản lý
Chức năng được hỗ trợ
Đăng nhập hệ thống.
Quản lý dữ liệu sản phẩm.
Quản lý dữ liệu khách hàng.
Quản lý dữ liệu nhân viên.
Quản lý dữ liệu nhà cung cấp.
Quản lý hóa đơn nhập.
Quản lý hóa đơn bán.
Thống kê doanh thu.
Giới hạn hệ thống
Chỉ hoạt động trên nền tảng Android.
Dữ liệu được lưu trữ cục bộ bằng SQLite.
Chưa hỗ trợ đồng bộ dữ liệu trực tuyến.
Chưa hỗ trợ nhiều chi nhánh.
CÔNG NGHỆ SỬ DỤNG
Ngôn ngữ lập trình
Java
Thiết kế giao diện
XML
Cơ sở dữ liệu
SQLite
IDE
Android Studio
Công cụ hỗ trợ
Android SDK
AVD Manager
Logcat
Gradle
Mô hình phát triển
SDLC (Software Development Life Cycle)
Kiến trúc phần mềm
Three Layer Architecture
KIẾN TRÚC 3 LỚP

Hệ thống được xây dựng theo mô hình kiến trúc 3 lớp:

Presentation Layer (UI)
          │
          ▼
Business Layer (BUS)
          │
          ▼
Data Access Layer (DAL)
          │
          ▼
SQLite Database
Presentation Layer (UI)

Lớp giao diện người dùng.

Chức năng:

Hiển thị dữ liệu.
Nhận dữ liệu từ người dùng.
Hiển thị thông báo.
Hiển thị kết quả xử lý.

Ví dụ:

LoginActivity
MainActivity
DanhMucActivity
SanPhamActivity
Business Layer (BUS)

Lớp xử lý nghiệp vụ.

Chức năng:

Kiểm tra dữ liệu.
Kiểm tra ràng buộc.
Xử lý nghiệp vụ.
Điều phối dữ liệu.

Ví dụ:

SanPhamBUS
DanhMucBUS
HoaDonBanBUS
HoaDonNhapBUS
Data Access Layer (DAL)

Lớp truy xuất dữ liệu.

Chức năng:

Kết nối SQLite.
Thực hiện câu lệnh SQL.
CRUD dữ liệu.
Trả kết quả cho BUS.

Ví dụ:

SanPhamDAL
DanhMucDAL
HoaDonNhapDAL
HoaDonBanDAL
CHỨC NĂNG HỆ THỐNG
1. Đăng nhập
Đăng nhập tài khoản.
Kiểm tra tên đăng nhập.
Kiểm tra mật khẩu.
Phân quyền người dùng.
2. Quản lý tài khoản
Chức năng
Thêm tài khoản.
Sửa tài khoản.
Xóa tài khoản.
Tìm kiếm tài khoản.
Thông tin quản lý
Mã tài khoản
Tên đăng nhập
Mật khẩu
Vai trò
3. Quản lý nhân viên
Chức năng
Thêm nhân viên.
Sửa nhân viên.
Xóa nhân viên.
Tìm kiếm nhân viên.
Thông tin quản lý
Mã nhân viên
Họ tên
Giới tính
Ngày sinh
Địa chỉ
Số điện thoại
4. Quản lý khách hàng
Chức năng
Thêm khách hàng.
Sửa khách hàng.
Xóa khách hàng.
Tìm kiếm khách hàng.
Thông tin quản lý
Mã khách hàng
Tên khách hàng
Địa chỉ
Số điện thoại
5. Quản lý nhà cung cấp
Chức năng
Thêm nhà cung cấp.
Sửa nhà cung cấp.
Xóa nhà cung cấp.
Tìm kiếm nhà cung cấp.
Thông tin quản lý
Mã nhà cung cấp
Tên nhà cung cấp
Địa chỉ
Số điện thoại
6. Quản lý danh mục sản phẩm
Chức năng
Thêm danh mục.
Sửa danh mục.
Xóa danh mục.
Tìm kiếm danh mục.
Thông tin quản lý
Mã danh mục
Tên danh mục
7. Quản lý thương hiệu
Chức năng
Thêm thương hiệu.
Sửa thương hiệu.
Xóa thương hiệu.
Tìm kiếm thương hiệu.
Thông tin quản lý
Mã thương hiệu
Tên thương hiệu
8. Quản lý sản phẩm
Chức năng
Thêm sản phẩm.
Sửa sản phẩm.
Xóa sản phẩm.
Tìm kiếm sản phẩm.
Thông tin quản lý
Mã sản phẩm
Tên sản phẩm
Danh mục
Thương hiệu
Giá nhập
Giá bán
Số lượng
Mô tả
9. Quản lý hóa đơn nhập
Chức năng
Lập hóa đơn nhập.
Sửa hóa đơn nhập.
Xóa hóa đơn nhập.
Xem chi tiết hóa đơn.
Thông tin quản lý
Mã hóa đơn nhập
Nhà cung cấp
Nhân viên
Ngày nhập
Tổng tiền
Chi tiết hóa đơn nhập
Mã sản phẩm
Tên sản phẩm
Số lượng
Đơn giá
10. Quản lý hóa đơn bán
Chức năng
Lập hóa đơn bán.
Xóa hóa đơn bán.
Xem chi tiết hóa đơn.
Thông tin quản lý
Mã hóa đơn bán
Khách hàng
Nhân viên
Ngày bán
Tổng tiền
Chi tiết hóa đơn bán
Mã sản phẩm
Tên sản phẩm
Số lượng
Đơn giá
11. Thống kê doanh thu
Chức năng
Thống kê theo ngày.
Thống kê theo tháng.
Thống kê theo năm.
Tổng doanh thu.
Tổng hóa đơn bán.
Tổng số sản phẩm bán ra.
CƠ SỞ DỮ LIỆU

Hệ thống sử dụng SQLite.

Danh sách bảng
TaiKhoan
MaTK
TenDangNhap
MatKhau
VaiTro
NhanVien
MaNV
HoTen
GioiTinh
NgaySinh
DiaChi
SoDienThoai
KhachHang
MaKH
TenKH
DiaChi
SoDienThoai
NhaCungCap
MaNCC
TenNCC
DiaChi
SoDienThoai
DanhMuc
MaDM
TenDM
ThuongHieu
MaTH
TenTH
SanPham
MaSP
TenSP
MaDM
MaTH
GiaNhap
GiaBan
SoLuong
MoTa
HoaDonNhap
MaHDN
MaNCC
MaNV
NgayNhap
TongTien
ChiTietHoaDonNhap
MaHDN
MaSP
SoLuong
DonGia
HoaDonBan
MaHDB
MaKH
MaNV
NgayBan
TongTien
ChiTietHoaDonBan
MaHDB
MaSP
SoLuong
DonGia
CẤU TRÚC SOURCE CODE
app/
│
├── UI/
│   ├── Login/
│   ├── TaiKhoan/
│   ├── NhanVien/
│   ├── KhachHang/
│   ├── NhaCungCap/
│   ├── DanhMuc/
│   ├── ThuongHieu/
│   ├── SanPham/
│   ├── HoaDonNhap/
│   ├── HoaDonBan/
│   └── ThongKe/
│
├── BUS/
│
├── DAL/
│
├── DTO/
│
├── Adapter/
│
├── Database/
│
├── Utils/
│
└── res/
    ├── layout/
    ├── drawable/
    ├── menu/
    ├── values/
    └── mipmap/
HƯỚNG DẪN CÀI ĐẶT
Yêu cầu
Windows 10/11
Android Studio
Android SDK
JDK 17
Clone dự án
git clone <repository-url>
Mở dự án
Open Android Studio
Open Project
Chọn thư mục dự án
Đồng bộ Gradle
Chờ Gradle Sync hoàn tất.
Chạy ứng dụng
Khởi động Android Emulator.
Hoặc kết nối điện thoại Android.
Nhấn Run.
HƯỚNG DẪN SỬ DỤNG
Bước 1

Đăng nhập hệ thống.

Bước 2

Chọn chức năng cần sử dụng từ menu.

Bước 3

Thực hiện các thao tác:

Thêm
Sửa
Xóa
Tìm kiếm
Bước 4

Theo dõi báo cáo thống kê doanh thu.

TÀI KHOẢN DEMO
Tên đăng nhập: admin
Mật khẩu: admin123

(Có thể thay đổi tùy dữ liệu khởi tạo trong SQLite)

KẾT QUẢ ĐẠT ĐƯỢC

✔ Hoàn thành hệ thống quản lý cửa hàng điện tử trên Android.

✔ Xây dựng thành công mô hình 3 lớp.

✔ Thiết kế cơ sở dữ liệu SQLite hoàn chỉnh.

✔ Quản lý đầy đủ sản phẩm, khách hàng, nhân viên và hóa đơn.

✔ Thực hiện chức năng thống kê doanh thu.

✔ Giao diện thân thiện và dễ sử dụng.

✔ Dữ liệu được lưu trữ ổn định trên thiết bị.

✔ Hệ thống hoạt động độc lập không cần Internet.

HƯỚNG PHÁT TRIỂN

Trong tương lai hệ thống có thể được mở rộng:

Đồng bộ dữ liệu trực tuyến.
Kết nối Firebase.
Quản lý nhiều chi nhánh.
Phân quyền nâng cao.
Xuất hóa đơn PDF.
In hóa đơn qua Bluetooth.
Sao lưu dữ liệu lên Cloud.
Thống kê bằng biểu đồ.
Tích hợp quét mã QR.
Tích hợp quét mã vạch sản phẩm.
Phát triển phiên bản Web Admin.
TÀI LIỆU THAM KHẢO
Android Developers Documentation.
Java Documentation.
SQLite Documentation.
Android Studio Documentation.
Giáo trình Lập trình Android.
Giáo trình Phân tích và Thiết kế Hệ thống Thông tin.
Android Open Source Project (AOSP).
Software Development Life Cycle (SDLC).
Tài liệu môn Phát triển Ứng dụng Di động.
Tài liệu môn Công nghệ Phần mềm.
GIẤY PHÉP

Dự án được phát triển phục vụ mục đích học tập và nghiên cứu tại Trường Đại học Sư phạm Kỹ thuật Hưng Yên.