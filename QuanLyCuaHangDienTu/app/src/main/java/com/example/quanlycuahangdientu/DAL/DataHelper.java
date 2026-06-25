package com.example.quanlycuahangdientu.DAL;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DataHelper extends SQLiteOpenHelper {
    private static final String DB_NAME ="QuanLyCuaHangDienTu.db";
    private static final int DB_VERSION =1;
    public DataHelper(Context context){
        super(context,DB_NAME,null,DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sqlTaiKhoan ="CREATE TABLE TaiKhoan (" +
                "TenDangNhap TEXT PRIMARY KEY," +
                "MatKhau TEXT," +
                "VaiTro TEXT)";
        String sqlNhanVien =
                "CREATE TABLE NhanVien(" +
                        "MaNV TEXT PRIMARY KEY," +
                        "Anh TEXT,"+
                        "HoTen TEXT," +
                        "SoDienThoai TEXT," +
                        "QueQuan TEXT," +
                        "Email TEXT ," +
                        "TenDangNhap TEXT," +
                        "FOREIGN KEY(TenDangNhap) REFERENCES TaiKhoan(TenDangNhap))";
        String sqlLoaiSanPham =
                "CREATE TABLE LoaiSanPham(" +
                        "MaLoai TEXT PRIMARY KEY," +
                        "TenLoai TEXT NOT NULL," +
                        "MoTa TEXT)";

        String sqlThuongHieu =
                "CREATE TABLE ThuongHieu(" +
                        "MaThuongHieu TEXT PRIMARY KEY," +
                        "TenThuongHieu TEXT NOT NULL," +
                        "MoTa TEXT)";

        String sqlSanPham =
                "CREATE TABLE SanPham(" +
                        "MaSP TEXT PRIMARY KEY," +
                        "TenSP TEXT NOT NULL," +
                        "GiaBan REAL NOT NULL," +
                        "SoLuong INTEGER DEFAULT 0," +
                        "BaoHanh INTEGER," +
                        "MoTa TEXT," +
                        "HinhAnh TEXT," +
                        "MaLoai TEXT," +
                        "MaThuongHieu TEXT," +
                        "FOREIGN KEY(MaLoai) REFERENCES LoaiSanPham(MaLoai)," +
                        "FOREIGN KEY(MaThuongHieu) REFERENCES ThuongHieu(MaThuongHieu))";
        String sqlKhachHang =
                "CREATE TABLE KhachHang(" +
                        "MaKH TEXT PRIMARY KEY," +
                        "HoTen TEXT NOT NULL," +
                        "SoDienThoai TEXT," +
                        "DiaChi TEXT," +
                        "Email TEXT," +
                        "GhiChu TEXT)";

        String sqlHoaDonBan =
                "CREATE TABLE HoaDonBan(" +
                        "MaHDB TEXT PRIMARY KEY," +
                        "NgayBan TEXT NOT NULL," +
                        "TongTien REAL DEFAULT 0," +
                        "MaKH TEXT," +
                        "MaNV TEXT," +
                        "FOREIGN KEY(MaKH) REFERENCES KhachHang(MaKH)," +
                        "FOREIGN KEY(MaNV) REFERENCES NhanVien(MaNV))";

        String sqlChiTietHoaDonBan =
                "CREATE TABLE ChiTietHoaDonBan(" +
                        "MaHDB TEXT," +
                        "MaSP TEXT," +
                        "SoLuong INTEGER NOT NULL," +
                        "DonGia REAL NOT NULL," +
                        "PRIMARY KEY(MaHDB,MaSP)," +
                        "FOREIGN KEY(MaHDB) REFERENCES HoaDonBan(MaHDB)," +
                        "FOREIGN KEY(MaSP) REFERENCES SanPham(MaSP))";

        String sqlHoaDonNhap =
                "CREATE TABLE HoaDonNhap(" +
                        "MaHDN TEXT PRIMARY KEY," +
                        "NgayNhap TEXT NOT NULL," +
                        "TongTien REAL DEFAULT 0," +
                        "MaNCC TEXT," +
                        "MaNV TEXT," +
                        "FOREIGN KEY(MaNCC) REFERENCES NhaCungCap(MaNCC)," +
                        "FOREIGN KEY(MaNV) REFERENCES NhanVien(MaNV))";

        String sqlChiTietHoaDonNhap =
                "CREATE TABLE ChiTietHoaDonNhap(" +
                        "MaHDN TEXT," +
                        "MaSP TEXT," +
                        "SoLuong INTEGER NOT NULL," +
                        "DonGiaNhap REAL NOT NULL," +
                        "PRIMARY KEY(MaHDN,MaSP)," +
                        "FOREIGN KEY(MaHDN) REFERENCES HoaDonNhap(MaHDN)," +
                        "FOREIGN KEY(MaSP) REFERENCES SanPham(MaSP))";

        String sqlNhaCungCap = "CREATE TABLE NhaCungCap(\n" +
                "    MaNCC TEXT PRIMARY KEY,\n" +
                "    TenNCC TEXT NOT NULL,\n" +
                "    DiaChi TEXT,\n" +
                "    SoDienThoai TEXT,\n" +
                "    Email TEXT,\n" +
                "    NguoiDaiDien TEXT,\n" +
                "    MaSoThue TEXT,\n" +
                "    TrangThai TEXT,\n" +
                "    GhiChu TEXT\n" +
                ")";


        db.execSQL(sqlLoaiSanPham);
        db.execSQL(sqlThuongHieu);
        db.execSQL(sqlSanPham);
        db.execSQL(sqlKhachHang);
        db.execSQL(sqlTaiKhoan);
        db.execSQL(sqlNhanVien);
        db.execSQL(sqlNhaCungCap);

        db.execSQL(sqlHoaDonBan);
        db.execSQL(sqlChiTietHoaDonBan);
        db.execSQL(sqlHoaDonNhap);
        db.execSQL(sqlChiTietHoaDonNhap);

        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP01','Điện thoại','Điện thoại thông minh')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP02','Laptop','Laptop văn phòng')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP03','Tablet','Máy tính bảng')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP04','Phụ kiện','Phụ kiện cho điện thoại')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP05','Thiết bị gia dụng','Thiết bị gia dụng')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP06','Thiết bị điện tử','Thiết bị điện tử')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP07','Thiết bị y tế','Thiết bị y tế')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP08','Thiết bị gia dụng','Thiết bị gia dụng')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP09','Thiết bị điện tử','Thiết bị điện tử')");
        db.execSQL("INSERT INTO LoaiSanPham VALUES('LSP10','Thiết bị y tế','Thiết bị y tế')");


        db.execSQL("INSERT INTO ThuongHieu VALUES('TH01','Samsung','Hãng điện thoại Samsung')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH02','Apple','Hãng điện thoại Apple')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH03','Xiaomi','Hãng điện thoại Xiaomi')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH04','Sony','Hãng điện thoại Sony')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH05','LG','Hãng điện thoại LG')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH06','Asus','Hãng laptop Asus')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH07','Dell','Hãng laptop Dell')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH08','HP','Hãng laptop HP')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH09','Lenovo','Hãng laptop Lenovo')");
        db.execSQL("INSERT INTO ThuongHieu VALUES('TH10','Acer','Hãng laptop Acer')");
// san pham
        // ================= SAN PHAM =================
        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP01','iPhone 15 Pro',29000000,10,12,'Điện thoại Apple cao cấp','anh_laptop.jpg','LSP01','TH02')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP02','Samsung Galaxy S24',24000000,15,12,'Điện thoại Samsung flagship','anh_laptop.jpg','LSP01','TH01')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP03','Xiaomi 14',18000000,20,12,'Điện thoại Xiaomi hiệu năng cao','anh_laptop.jpg','LSP01','TH03')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP04','Sony Xperia 1 V',26000000,8,12,'Điện thoại Sony chụp ảnh đẹp','anh_laptop.jpg','LSP01','TH04')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP05','iPad Air',16000000,12,12,'Máy tính bảng Apple','anh_laptop.jpg','LSP03','TH02')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP06','Laptop Dell XPS 13',32000000,5,24,'Laptop mỏng nhẹ cao cấp','anh_laptop.jpg','LSP02','TH07')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP07','Laptop Asus Vivobook',15000000,18,24,'Laptop văn phòng','anh_laptop.jpg','LSP02','TH06')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP08','Tai nghe AirPods Pro',5500000,30,6,'Tai nghe không dây','anh_laptop.jpg','LSP04','TH02')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP09','Sạc nhanh Samsung 25W',450000,50,3,'Sạc nhanh chính hãng','anh_laptop.jpg','LSP04','TH01')");

        db.execSQL("INSERT INTO SanPham VALUES" +
                "('SP10','MacBook Air M2',28000000,7,24,'Laptop Apple mỏng nhẹ','anh_laptop.jpg','LSP02','TH02')");
        // dữ liệu mẫu
        db.execSQL("INSERT INTO TaiKhoan VALUES('admin','123','Admin')");
        db.execSQL("INSERT INTO TaiKhoan VALUES('nv01','123','NhanVien')");

        // du lieu nha cung cap
        db.execSQL("INSERT INTO NhaCungCap VALUES('NCC01','Công ty A','Địa chỉ A','0123456789','DucTinh@gmail.com','Người đại diện A','Mã số thuế A','Đang hợp tác','Ghi chú A')");
        db.execSQL("INSERT INTO NhaCungCap VALUES('NCC02','Công ty B','Địa chỉ B','0123456789','DucTinh@gmail.com','Người đại diện B','Mã số thuế B','Đang hợp tác','Ghi chú B')");
        db.execSQL("INSERT INTO NhaCungCap VALUES('NCC03','Công ty C','Địa chỉ C','0123456789','DucTinh@gmail.com','Người đại diện C','Mã số thuế C','Đang hợp tác','Ghi chú C')");
        db.execSQL("INSERT INTO NhaCungCap VALUES('NCC04','Công ty D','Địa chỉ D','0123456789','DucTinh@gmail.com','Người đại diện D','Mã số thuế D','Đang hợp tác','Ghi chú D')");
        db.execSQL("INSERT INTO NhaCungCap VALUES('NCC05','Công ty E','Địa chỉ E','0123456789','DucTinh@gmail.com','Người đại diện E','Mã số thuế E','Đang hợp tác','Ghi chú E')");

        // KhachHang
        db.execSQL("INSERT INTO KhachHang VALUES('KH01','Nguyễn Văn A','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú A')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH02','Nguyễn Văn B','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú B')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH03','Nguyễn Văn C','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú C')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH04','Nguyễn Văn D','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú D')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH05','Nguyễn Văn E','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú E')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH06','Nguyễn Văn F','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú F')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH07','Nguyễn Văn G','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú G')");
        db.execSQL("INSERT INTO KhachHang VALUES('KH08','Nguyễn Văn H','0123456789','Hà Nội','DucTinh@gmail.com','Ghi chú H')");
        db.execSQL(
                "INSERT INTO NhanVien VALUES(" +
                        "'NV01'," +
                        "'icon_khachhang'," +
                        "'Nguyen Van A'," +
                        "'0912345678'," +
                        "'Ha Noi'," +
                        "'a@gmail.com'," +
                        "'nv01')");           // TenDangNhap
        db.execSQL("INSERT INTO ChiTietHoaDonNhap VALUES('HDN001','SP01',5,25000000)");

        db.execSQL("INSERT INTO ChiTietHoaDonNhap VALUES('HDN002','SP03',10,17000000)");

        db.execSQL("INSERT INTO ChiTietHoaDonNhap VALUES('HDN003','SP05',4,15000000)");
        // ThuongHieu

        db.execSQL("INSERT INTO HoaDonNhap VALUES('HDN001','01/06/2026 10:00:00',0,'NCC01','NV01')");
        db.execSQL("INSERT INTO HoaDonNhap VALUES('HDN002','02/06/2026 14:30:00',0,'NCC02','NV01')");
        db.execSQL("INSERT INTO HoaDonNhap VALUES('HDN003','03/06/2026 09:15:00',0,'NCC03','NV01')");

        db.execSQL("INSERT INTO HoaDonBan VALUES('HDB001','05/06/2026 09:00:00',0,'KH01','NV01')");
        db.execSQL("INSERT INTO HoaDonBan VALUES('HDB002','06/06/2026 14:20:00',0,'KH02','NV01')");
        db.execSQL("INSERT INTO HoaDonBan VALUES('HDB003','07/06/2026 16:45:00',0,'KH03','NV01')");

        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB001','SP01',1,29000000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB001','SP08',2,5500000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB002','SP02',1,24000000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB002','SP09',3,450000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB003','SP05',1,16000000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB003','SP07',1,15000000)");
        db.execSQL("INSERT INTO ChiTietHoaDonBan VALUES('HDB003','SP08',1,5500000)");
    }





    @Override

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
