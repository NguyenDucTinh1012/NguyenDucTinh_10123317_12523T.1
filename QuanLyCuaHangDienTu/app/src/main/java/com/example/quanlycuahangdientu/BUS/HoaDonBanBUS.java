package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.HoaDonBanDAL;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;

import java.util.ArrayList;

public class HoaDonBanBUS {
    private HoaDonBanDAL hoaDonBanDAL;
    public HoaDonBanBUS(Context context) {
        hoaDonBanDAL = new HoaDonBanDAL(context);
    }

    public ArrayList<HoaDonBanDTO> getAllHoaDonBan() {
        return hoaDonBanDAL.getAllHoaDonBan();
    }

    public boolean themHoaDonBanFull(HoaDonBanDTO hdb, ArrayList<ChiTietHoaDonBanDTO> dsChiTiet) {
        return hoaDonBanDAL.themHoaDonBanFull(hdb, dsChiTiet);
    }

    // THÊM 2 HÀM NÀY
    public HoaDonBanDTO getHoaDonByMa(String maHDB) {
        return hoaDonBanDAL.getHoaDonByMa(maHDB);
    }
    public ArrayList<ChiTietHoaDonBanDTO> getChiTietByMa(String maHDB) {
        return hoaDonBanDAL.getChiTietByMa(maHDB);
    }
    public boolean xoaHoaDon(String maHDB){
        return hoaDonBanDAL.XoaHDB(maHDB);
    }
    public ArrayList<HoaDonBanDTO> timKiem(String tuKhoa) {
        return hoaDonBanDAL.timKiem(tuKhoa);
    }

 
}