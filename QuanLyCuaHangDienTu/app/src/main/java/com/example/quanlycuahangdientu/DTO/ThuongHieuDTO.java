package com.example.quanlycuahangdientu.DTO;

public class ThuongHieuDTO {
    String maThuongHieu;
    String tenThuongHieu;
    String moTa;

    public ThuongHieuDTO() {
    }

    public ThuongHieuDTO(String maThuongHieu, String tenThuongHieu, String moTa) {
        this.maThuongHieu = maThuongHieu;
        this.tenThuongHieu = tenThuongHieu;
        this.moTa = moTa;
    }
    public String getMaThuongHieu() {
        return maThuongHieu;

    }
    public void setMaThuongHieu(String maThuongHieu) {
        this.maThuongHieu = maThuongHieu;
    }
    public String getTenThuongHieu() {
        return tenThuongHieu;
    }
    public void setTenThuongHieu(String tenThuongHieu) {
        this.tenThuongHieu = tenThuongHieu;
    }
    public String getMoTa() {
        return moTa;
    }
    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    public String toString() {
        return tenThuongHieu +"\n"+ moTa;
    }
}
