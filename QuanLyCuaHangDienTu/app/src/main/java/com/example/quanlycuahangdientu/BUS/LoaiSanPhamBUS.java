package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.LoaiSanPhamDAL;
import com.example.quanlycuahangdientu.DTO.LoaiSanPhamDTO;

import java.util.ArrayList;

public class LoaiSanPhamBUS {
    private LoaiSanPhamDAL loaiSanPhamDAL;
    public LoaiSanPhamBUS(Context context){
        loaiSanPhamDAL = new LoaiSanPhamDAL(context);
    }

    public ArrayList<LoaiSanPhamDTO> getAllLoaiSP() {
        return loaiSanPhamDAL.getAllLoaiSP();
    }
    public void ThemLoaiSP(LoaiSanPhamDTO lsp){
        loaiSanPhamDAL.ThemLoaiSP(lsp);
    }
    public void SuaLoaiSP(LoaiSanPhamDTO lsp){
        loaiSanPhamDAL.SuaLoaiSP(lsp);
    }
    public void XoaLoaiSP(String maLoai){
        loaiSanPhamDAL.XoaLoaiSP(maLoai);
    }
    public boolean kiemTraTrungMa(String maLoai){
        return loaiSanPhamDAL.kiemTraTrungMa(maLoai);
    }
    public ArrayList<LoaiSanPhamDTO> timKiemLoaiSP(String tenLoai){
        return loaiSanPhamDAL.timKiemLoaiSP(tenLoai);
    }

}
