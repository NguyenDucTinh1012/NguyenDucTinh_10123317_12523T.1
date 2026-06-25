package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.HoaDonNhapDAL;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonNhapDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;

import java.util.ArrayList;

public class HoaDonNhapBUS {
    private HoaDonNhapDAL hoaDonNhapDAL;
    public HoaDonNhapBUS(Context context) {
        hoaDonNhapDAL = new HoaDonNhapDAL(context);
    }
    public ArrayList<HoaDonNhapDTO> getAllHoaDonNhap() {
        return hoaDonNhapDAL.getAllHoaDonNhap();
    }
    public boolean themHoaDonNhapFull(HoaDonNhapDTO hdn, ArrayList<ChiTietHoaDonNhapDTO> dsChiTiet) {
        return hoaDonNhapDAL.themHoaDonNhapFull(hdn, dsChiTiet);
    }
    public HoaDonNhapDTO getHoaDonByMa(String maHDN) {
        return hoaDonNhapDAL.getHoaDonByMa(maHDN);
    }
    public ArrayList<ChiTietHoaDonNhapDTO> getChiTietByMa(String maHDN) {
        return hoaDonNhapDAL.getChiTietByMa(maHDN);
    }
    public boolean xoaHoaDonNhapFull(String maHDN) {
        return hoaDonNhapDAL.xoaHoaDonNhapFull(maHDN);
    }
    public ArrayList<HoaDonNhapDTO> timKiemHoaDon(String keyword) {
        return hoaDonNhapDAL.timKiemHoaDon(keyword);
    }

}
