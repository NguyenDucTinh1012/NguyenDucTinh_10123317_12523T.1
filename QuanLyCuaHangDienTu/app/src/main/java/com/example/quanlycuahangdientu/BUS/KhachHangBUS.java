package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.KhachHangDAL;
import com.example.quanlycuahangdientu.DTO.KhachHangDTO;

import java.util.ArrayList;

public class KhachHangBUS {
    private KhachHangDAL khachHangDAL;
    public KhachHangBUS(Context context) {
        khachHangDAL = new KhachHangDAL(context);
    }
    public ArrayList<KhachHangDTO> getAllKhachHang() {
        return khachHangDAL.getAllKhachHang();
    }
    public void ThemKhachHang(KhachHangDTO kh) {
        khachHangDAL.ThemKhachHang(kh);
    }
    public void SuaKhachHang(KhachHangDTO kh) {
        khachHangDAL.SuaKhachHang(kh);
    }
    public void XoaKhachHang(String maKH) {
        khachHangDAL.XoaKhachHang(maKH);
    }
    public ArrayList<KhachHangDTO> timKiemKhachHang(String tuKhoa) {
        return khachHangDAL.timKiemKhachHang(tuKhoa);
    }
    public boolean kiemTraTrungMa(String maKH) {
        return khachHangDAL.kiemTraTrungMa(maKH);
    }
    public KhachHangDTO LayKhachHangTheoMa(String maKH) {
        return khachHangDAL.LayKhachHangTheoMa(maKH);
    }
}
