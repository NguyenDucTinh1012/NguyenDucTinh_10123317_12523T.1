package com.example.quanlycuahangdientu.DTO;

public class LoaiSanPhamDTO {
    String maLoai;
    String tenLoai;
    String moTa;
    public LoaiSanPhamDTO() {
    }
    public LoaiSanPhamDTO(String maLoai, String tenLoai, String moTa) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
        this.moTa = moTa;
    };
    public String getMaLoai() {
        return maLoai;
    }
    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }
    public String getTenLoai() {
        return tenLoai;
    }
    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
    public String getMoTa() {
        return moTa;
    }
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    @Override
    public String toString() {
        return tenLoai + "\n" + moTa;
    }

}
