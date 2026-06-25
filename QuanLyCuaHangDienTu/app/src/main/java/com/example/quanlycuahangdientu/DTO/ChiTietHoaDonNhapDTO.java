package com.example.quanlycuahangdientu.DTO;

public class ChiTietHoaDonNhapDTO {
    private String maHDN;
    private String ngayNhap;
    private Double tongTien;

    private String tenNCC;
    private String diaChiNCC;
    private String sdtNCC;

    private String tenNV;
    private String sdtNV;
    private String tenSP;
String maSP;
    private int soLuong;
    private Double donGiaNhap;
    private Double thanhTien;
    public ChiTietHoaDonNhapDTO() {}
    public ChiTietHoaDonNhapDTO(String maHDN,String maSP,int soLuong,Double donGiaNhap){
        this.maHDN = maHDN;
        this.maSP = maSP;
        this.soLuong = soLuong;
        this.donGiaNhap = donGiaNhap;
    }

    public ChiTietHoaDonNhapDTO(String maHDN, String ngayNhap, Double tongTien, String tenNCC, String diaChiNCC, String sdtNCC, String tenNV, String sdtNV, String tenSP, int soLuong, Double donGiaNhap, Double thanhTien){
        this.maHDN = maHDN;
        this.ngayNhap = ngayNhap;
        this.tongTien = tongTien;
        this.tenNCC = tenNCC;
        this.diaChiNCC = diaChiNCC;
        this.sdtNCC = sdtNCC;
        this.tenNV = tenNV;
        this.sdtNV = sdtNV;
        this.tenSP = tenSP;
        this.soLuong = soLuong;
        this.donGiaNhap = donGiaNhap;
        this.thanhTien = thanhTien;
    }
    public String getMaHDN() {
        return maHDN;
    }
    public void setMaHDN(String maHDN) {
        this.maHDN = maHDN;
    }
    public String getNgayNhap() {
        return ngayNhap;
    }
    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }
    public Double getTongTien() {
        return tongTien;
    }
    public void setTongTien(Double tongTien) {
        this.tongTien = tongTien;
    }
    public String getTenNCC() {
        return tenNCC;
    }
    public void setTenNCC(String tenNCC) {
        this.tenNCC = tenNCC;
    }
    public String getDiaChiNCC() {
        return diaChiNCC;
    }
    public void setDiaChiNCC(String diaChiNCC) {
        this.diaChiNCC = diaChiNCC;
    }
    public String getSdtNCC() {
        return sdtNCC;
    }
    public void setSdtNCC(String sdtNCC) {
        this.sdtNCC = sdtNCC;
    }
    public String getTenNV() {
        return tenNV;
    }
    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }
    public String getSdtNV() {
        return sdtNV;
    }
    public void setSdtNV(String sdtNV) {
        this.sdtNV = sdtNV;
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
    public Double getDonGiaNhap() {
        return donGiaNhap;
    }
    public void setDonGiaNhap(Double donGiaNhap) {
        this.donGiaNhap = donGiaNhap;
    }
    public Double getThanhTien() {
        return thanhTien;
    }
    public void setThanhTien(Double thanhTien) {
        this.thanhTien = thanhTien;
    }
    public String getMaSP() {
        return maSP;
    }
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

}
