package com.example.quanlycuahangdientu.DTO;

public class ChiTietHoaDonBanDTO {
    private String maHDB;
    private String maSP;
    private String tenSP; // Dùng để hiển thị tên sản phẩm lên danh sách/RecyclerView
    private int soLuong;
    private double donGia;

    public ChiTietHoaDonBanDTO() {
    }

    public ChiTietHoaDonBanDTO(String maHDB, String maSP, int soLuong, double donGia) {
        this.maHDB = maHDB;
        this.maSP = maSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaHDB() {
        return maHDB;
    }

    public void setMaHDB(String maHDB) {
        this.maHDB = maHDB;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }
}