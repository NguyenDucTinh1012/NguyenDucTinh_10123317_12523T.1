package com.example.quanlycuahangdientu.DTO;

public class NhanVienDTO {
    private String maNV;
    private String anh;
    private String hoTen;
    private String soDienThoai;
    private String queQuan;
    private String email;
    private String tenDangNhap;
    private String vaiTro;
    public NhanVienDTO() {
    }


    public NhanVienDTO(String maNV, String anh, String hoTen, String soDienThoai, String queQuan, String email, String tenDangNhap) {
        this.maNV = maNV;
        this.anh = anh;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.queQuan = queQuan;
        this.email = email;
        this.tenDangNhap = tenDangNhap;
    }
    public NhanVienDTO(String maNV, String anh, String hoTen, String soDienThoai, String queQuan, String email, String tenDangNhap,String vaiTro) {
        this.maNV = maNV;
        this.anh = anh;
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.queQuan = queQuan;
        this.email = email;
        this.tenDangNhap = tenDangNhap;
        this.vaiTro = vaiTro;
    }
    public String getMaNV() {
        return maNV;

    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getAnh() {
        return anh;
    }
    public void setAnh(String anh) {
        this.anh = anh;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    }
    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    public String getQueQuan() {
        return queQuan;
    }
    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTenDangNhap() {
        return tenDangNhap;
    }
    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }
    public String getVaiTro() {
        return vaiTro;
    }
    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }
}
