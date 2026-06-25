package com.example.quanlycuahangdientu.DTO;

public class NhaCungCapDTO {
    String MaNCC;
    String TenNCC;
    String DiaChi;
    String SoDienThoai;
    String Email;
    String NguoiDaiDien;
    String MaSoThue;
    String TrangThai;
    String GhiChu;

    public NhaCungCapDTO() {
    }

    public NhaCungCapDTO(String maNCC, String tenNCC, String diaChi, String soDienThoai, String email, String nguoiDaiDien, String maSoThue, String trangThai, String ghiChu) {
        this.MaNCC = maNCC;
        this.TenNCC = tenNCC;
        this.DiaChi = diaChi;
        this.SoDienThoai = soDienThoai;
        this.Email = email;
        this.NguoiDaiDien = nguoiDaiDien;
        this.MaSoThue = maSoThue;
        this.TrangThai = trangThai;
        this.GhiChu = ghiChu;
    }

    public String getMaNCC() {
         return MaNCC;
    }
    public void setMaNCC(String maNCC) {
        this.MaNCC = maNCC;
    }
    public String getTenNCC() {
        return TenNCC;
    }
    public void setTenNCC(String tenNCC) {
        this.TenNCC = tenNCC;
    }
    public String getDiaChi() {
        return DiaChi;
    }
    public void setDiaChi(String diaChi) {
        this.DiaChi = diaChi;
    }
    public String getSoDienThoai() {
        return SoDienThoai;
    }
    public void setSoDienThoai(String soDienThoai) {
        this.SoDienThoai = soDienThoai;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        this.Email = email;
    }
    public String getNguoiDaiDien() {
        return NguoiDaiDien;
    }
    public void setNguoiDaiDien(String nguoiDaiDien) {
        this.NguoiDaiDien = nguoiDaiDien;
    }
    public String getMaSoThue() {
        return MaSoThue;
    }
    public void setMaSoThue(String maSoThue) {
        this.MaSoThue = maSoThue;
    }
    public String getTrangThai() {
        return TrangThai;
    }
    public void setTrangThai(String trangThai) {
        this.TrangThai = trangThai;
    }
    public String getGhiChu() {
        return GhiChu;
    }
    public void setGhiChu(String ghiChu) {
        this.GhiChu = ghiChu;
    }

}
