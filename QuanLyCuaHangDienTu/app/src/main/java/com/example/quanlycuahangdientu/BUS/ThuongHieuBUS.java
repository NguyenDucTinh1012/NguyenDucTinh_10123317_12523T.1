package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.ThuongHieuDAL;
import com.example.quanlycuahangdientu.DTO.ThuongHieuDTO;

import java.util.ArrayList;

public class ThuongHieuBUS {
    ThuongHieuDAL thuongHieuDAL;
    public ThuongHieuBUS(Context context) {
        thuongHieuDAL = new ThuongHieuDAL(context);

    }
    public void themThuongHieu(ThuongHieuDTO thuongHieu) {
        thuongHieuDAL.ThemThuongHieu(thuongHieu);
    }
    public void suaThuongHieu(ThuongHieuDTO thuongHieu) {
        thuongHieuDAL.SuaThuongHieu(thuongHieu);
    }
    public void xoaThuongHieu(String maTH) {
        thuongHieuDAL.XoaThuongHieu(maTH);
    }
    public ArrayList<ThuongHieuDTO> getAllThuongHieu() {
        return thuongHieuDAL.getAllThuongHieu();
    }
    public ArrayList<ThuongHieuDTO> timKiemThuongHieu(String ten) {
        return thuongHieuDAL.timKiemThuongHieu(ten);
    }
   public boolean KiemTraTrungMa(String maTH) {
        return thuongHieuDAL.kiemTraTrungMa(maTH);
   }

}
