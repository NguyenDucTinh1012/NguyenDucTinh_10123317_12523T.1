package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.NhanVienDAL;
import com.example.quanlycuahangdientu.DTO.NhanVienDTO;

import java.util.ArrayList;

public class NhanVienBUS {
    private NhanVienDAL nhanVienDAL;
    public NhanVienBUS(Context context) {
        nhanVienDAL = new NhanVienDAL(context);
    }
    public ArrayList<NhanVienDTO> getAllNhanVien() {
        return nhanVienDAL.getAllNhanVien();
    }
    public void ThemNhanVien(NhanVienDTO nv) {
        nhanVienDAL.ThemNhanVien(nv);
    }
    public void SuaNhanVien(NhanVienDTO nv) {
        nhanVienDAL.SuaNhanVien(nv);
    }
    public void XoaNhanVien(String maNV) {
        nhanVienDAL.XoaNhanVien(maNV);
    }
    public ArrayList<String> timKiemNhanVien(String ten){
        return nhanVienDAL.timKiemNhanVien(ten);
    }
    public NhanVienDTO getNhanVienByMa(String maNV) {
        return nhanVienDAL.getNhanVienByMa(maNV);
    }
    public boolean KiemTraTrungMa(String maNV) {
        return nhanVienDAL.kiemTratrungMa(maNV);
    }

}
