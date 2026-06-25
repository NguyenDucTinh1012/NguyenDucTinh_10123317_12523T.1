package com.example.quanlycuahangdientu.DTO;

public class HoaDonBanDTO {
    private String maHDB;
    private String ngayBan;
    private double tongTien;
    private String maKH;
    private String maNV;
    private String tenKhachHang; // Dùng để hiển thị lên Spinner/RecyclerView
    private String tenNhanVien;  // Dùng để hiển thị lên Spinner/RecyclerView

    public HoaDonBanDTO() {}

    public String getMaHDB() { return maHDB; }
    public void setMaHDB(String maHDB) { this.maHDB = maHDB; }

    public String getNgayBan() { return ngayBan; }
    public void setNgayBan(String ngayBan) { this.ngayBan = ngayBan; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public String getMaNV() { return maNV; }
    public void setMaNV(String maNV) { this.maNV = maNV; }

    public String getTenKhachHang() { return tenKhachHang; }
    public void setTenKhachHang(String tenKhachHang) { this.tenKhachHang = tenKhachHang; }

    public String getTenNhanVien() { return tenNhanVien; }
    public void setTenNhanVien(String tenNhanVien) { this.tenNhanVien = tenNhanVien; }
}
