package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.BaoCaoDAL;

public class BaoCaoBUS {

    BaoCaoDAL baoCaoDAL;

    public BaoCaoBUS(Context context) {
        baoCaoDAL = new BaoCaoDAL(context);
    }

    public double getTongDoanhThu(String tuNgay, String denNgay) {
        return baoCaoDAL.getTongDoanhThu(tuNgay, denNgay);
    }

    public int getTongHoaDon(String tuNgay, String denNgay) {
        return baoCaoDAL.getTongHoaDon(tuNgay, denNgay);
    }

    public int getTongSanPham(String tuNgay, String denNgay) {
        return baoCaoDAL.getTongSanPham(tuNgay, denNgay);
    }
}