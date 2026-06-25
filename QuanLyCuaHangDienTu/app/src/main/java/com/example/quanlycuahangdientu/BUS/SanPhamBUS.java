package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.SanPhamDAL;
import com.example.quanlycuahangdientu.DTO.SanPhamDTO;

import java.util.ArrayList;

public class SanPhamBUS {
    private SanPhamDAL sanPhamDAL;
    public SanPhamBUS(Context context) {
        sanPhamDAL = new SanPhamDAL(context);
    }
    public ArrayList<SanPhamDTO> getAllSanPham() {
        return sanPhamDAL.getAllSanPham();
    }
    public void ThemSanPham(SanPhamDTO sp) {
        sanPhamDAL.ThemSanPham(sp);
    }
    public void SuaSanPham(SanPhamDTO sp) {
        sanPhamDAL.SuaSanPham(sp);
    }
    public void XoaSanPham(String maSP) {
        sanPhamDAL.XoaSanPham(maSP);
    }
    public ArrayList<SanPhamDTO> timKiemSanPham(String tenSP) {
        return sanPhamDAL.timKiemSanPham(tenSP);
    }
    public ArrayList<SanPhamDTO> timTheoThuongHieu(String maTH) {
        return sanPhamDAL.timTheoThuongHieu(maTH);
    }
    public ArrayList<SanPhamDTO> timTheoLoai(String maLoai) {
        return sanPhamDAL.timTheoLoai(maLoai);
    }
    public boolean kiemTraTrungMa(String maSP) {
        return sanPhamDAL.kiemTraTrungMa(maSP);
    }
    public SanPhamDTO LaySanPhamTheoMa(String maSP) {
        return sanPhamDAL.LaySanPhamTheoMa(maSP);
    }

}
