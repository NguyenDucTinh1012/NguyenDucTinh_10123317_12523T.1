package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.KhachHangDTO;

import java.util.ArrayList;

public class KhachHangDAL {
    public DataHelper datahelper;

    public KhachHangDAL(Context context) {
        datahelper = new DataHelper(context);
    }

    public ArrayList<KhachHangDTO> getAllKhachHang() {
        ArrayList<KhachHangDTO> ds = new ArrayList<>();
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM KhachHang", null);
        while (c.moveToNext()) {
            KhachHangDTO kh = new KhachHangDTO();
            kh.setMaKH(c.getString(0));
            kh.setHoTen(c.getString(1));
            kh.setSoDienThoai(c.getString(2));
            kh.setDiaChi(c.getString(3));
            kh.setEmail(c.getString(4));
            kh.setGhiChu(c.getString(5));
            ds.add(kh);
        }
        c.close();
        db.close();
        return ds;
    }

    public void ThemKhachHang(KhachHangDTO kh) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("INSERT INTO KhachHang VALUES(?,?,?,?,?,?)",
                new Object[]{kh.getMaKH(), kh.getHoTen(), kh.getSoDienThoai(), kh.getDiaChi(), kh.getEmail(), kh.getGhiChu()});
        db.close();

    }

    public void SuaKhachHang(KhachHangDTO kh) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("UPDATE KhachHang SET HoTen=?,SoDienThoai=?,DiaChi=?,Email=?,GhiChu=? WHERE MaKH=?", new Object[]{
                kh.getHoTen(), kh.getSoDienThoai(), kh.getDiaChi(), kh.getEmail(), kh.getGhiChu(), kh.getMaKH()
        });
        db.close();
    }

    public void XoaKhachHang(String maKH) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("DELETE FROM KhachHang WHERE MaKH=?",
                new Object[]{maKH});
        db.close();
    }

    public ArrayList<KhachHangDTO> timKiemKhachHang(String tuKhoa) {
        ArrayList<KhachHangDTO> ds = new ArrayList<>();
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM KhachHang WHERE HoTen LIKE ?", new String[]{"%" + tuKhoa + "%"});
        while (c.moveToNext()) {
            KhachHangDTO kh = new KhachHangDTO();
            kh.setMaKH(c.getString(0));
            kh.setHoTen(c.getString(1));
            kh.setSoDienThoai(c.getString(2));
            kh.setDiaChi(c.getString(3));
            kh.setEmail(c.getString(4));
            kh.setGhiChu(c.getString(5));
            ds.add(kh);
        }
        c.close();
        db.close();
        return ds;
    }

    public boolean kiemTraTrungMa(String maKH) {
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT 1 FROM KhachHang WHERE MaKH=?", new String[]{maKH});
        boolean tonTai = c.moveToFirst();
        c.close();
        db.close();
        return tonTai;
    }

    public KhachHangDTO LayKhachHangTheoMa(String maKH) {
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM KhachHang WHERE MaKH=?", new String[]{maKH});
        KhachHangDTO kh = null;
        if (c.moveToFirst()) {
            kh = new KhachHangDTO();
            kh.setMaKH(c.getString(0));
            kh.setHoTen(c.getString(1));
            kh.setSoDienThoai(c.getString(2));
            kh.setDiaChi(c.getString(3));
            kh.setEmail(c.getString(4));
            kh.setGhiChu(c.getString(5));
        }
        c.close();
        db.close();
        return kh;
    }


}
