package com.example.quanlycuahangdientu.DTO;

public class SanPhamDTO {
    private String maSP;
    private String tenSP;
    private double giaBan;
    private int soLuong;
    private String baoHanh;
    private String moTa;
    private String hinhAnh;
    private String maLoai;
    private String maThuongHieu;

    public SanPhamDTO() {
    }

    public SanPhamDTO(String maSP, String tenSP, double giaBan, int soLuong, String baoHanh, String moTa, String hinhAnh, String maLoai, String maThuongHieu) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
        this.baoHanh = baoHanh;
        this.moTa = moTa;
        this.hinhAnh = hinhAnh;
        this.maLoai = maLoai;
        this.maThuongHieu = maThuongHieu;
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
    public double getGiaBan() {
        return giaBan;
    }
    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }
    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    public String getBaoHanh() {
        return baoHanh;
    }
    public void setBaoHanh(String baoHanh) {
        this.baoHanh = baoHanh;
    }
    public String getMoTa() {
        return moTa;
    }
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    public String getHinhAnh() {
        return hinhAnh;
    }
    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }
    public String getMaLoai() {
        return maLoai;
    }
    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }
    public String getMaThuongHieu() {
        return maThuongHieu;
    }
    public void setMaThuongHieu(String maThuongHieu) {
        this.maThuongHieu = maThuongHieu;
    }

}

