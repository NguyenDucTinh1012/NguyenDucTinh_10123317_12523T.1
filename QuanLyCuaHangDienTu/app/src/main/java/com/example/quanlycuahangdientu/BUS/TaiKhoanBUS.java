package com.example.quanlycuahangdientu.BUS;

import android.content.Context;
import android.database.Cursor;

import com.example.quanlycuahangdientu.DAL.taiKhoanDAL;
import com.example.quanlycuahangdientu.DTO.TaiKhoanDTO;

import java.util.ArrayList;

public class TaiKhoanBUS {
    private taiKhoanDAL taikhoanDAL;

    public TaiKhoanBUS(Context context) {
        taikhoanDAL = new taiKhoanDAL(context);
    }

    public TaiKhoanDTO dangNhap(
            String user,
            String pass){

        return taikhoanDAL.dangNhap(user,pass);
    }
    public boolean KiemTraTrungMa(String tenDangNhap) {
        return taikhoanDAL.KiemTraTrungMa(tenDangNhap);
    }
    public void themTaiKhoan(TaiKhoanDTO tk) {
        taikhoanDAL.themTaiKhoan(tk);
    }
    public void suaTaiKhoan(TaiKhoanDTO tk) {
        taikhoanDAL.suaTaiKhoan(tk);
    }

    public void xoaTaiKhoan(String tenDangNhap) {
        taikhoanDAL.xoaTaiKhoan(tenDangNhap);
    }
    public ArrayList<String> layTatCaTaiKhoan() {
        return taikhoanDAL.layTatCaTaiKhoan();
    }
    public ArrayList<String> timKiem(String tenDangNhap) {
        return taikhoanDAL.timKiem(tenDangNhap);
    }
    public ArrayList<String> timKiemTheoVaiTro(String vaiTro) {
        return taikhoanDAL.timKiemTheoVaiTro(vaiTro);
    }
    public ArrayList<String> getDanhSachTaiKhoan() {
        return taikhoanDAL.getDanhSachTaiKhoan();
    }
}
