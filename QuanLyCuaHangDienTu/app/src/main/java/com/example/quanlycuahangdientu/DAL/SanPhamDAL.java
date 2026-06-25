package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.SanPhamDTO;

import java.util.ArrayList;

public class SanPhamDAL {
    public DataHelper datahelper;

    public SanPhamDAL(Context context) {
        datahelper = new DataHelper(context);
    }

    public ArrayList<SanPhamDTO> getAllSanPham() {
        ArrayList<SanPhamDTO> ds = new ArrayList<>();
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM SanPham", null);
        while (c.moveToNext()) {
            SanPhamDTO sp = new SanPhamDTO();
            sp.setMaSP(c.getString(0));
            sp.setTenSP(c.getString(1));
            sp.setGiaBan(c.getDouble(2));
            sp.setSoLuong(c.getInt(3));
            sp.setBaoHanh(c.getString(4));
            sp.setMoTa(c.getString(5));
            sp.setHinhAnh(c.getString(6));
            sp.setMaLoai(c.getString(7));
            sp.setMaThuongHieu(c.getString(8));
            ds.add(sp);
        }
        c.close();
        db.close();
        return ds;

    }

    public void ThemSanPham(SanPhamDTO sp) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("INSERT INTO SanPham VALUES(?,?,?,?,?,?,?,?,?)", new Object[]{
                sp.getMaSP(), sp.getTenSP(), sp.getGiaBan(), sp.getSoLuong(), sp.getBaoHanh(), sp.getMoTa(), sp.getHinhAnh(), sp.getMaLoai(), sp.getMaThuongHieu()

        });
        db.close();

    }

    public void SuaSanPham(SanPhamDTO sp) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("UPDATE SanPham SET TenSP=?,GiaBan=?,SoLuong=?,BaoHanh=?,MoTa=?,HinhAnh=?,MaLoai=?,MaThuongHieu=? WHERE MaSP=?",
                new Object[]{
                        sp.getTenSP(), sp.getGiaBan(), sp.getSoLuong(), sp.getBaoHanh(), sp.getMoTa(), sp.getHinhAnh(), sp.getMaLoai(), sp.getMaThuongHieu(), sp.getMaSP()
                });
        db.close();
    }

    public void XoaSanPham(String maSP) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("DELETE FROM SanPham WHERE MaSP=?", new Object[]{maSP});
        db.close();
    }

    public ArrayList<SanPhamDTO> timKiemSanPham(String tenSP) {
        ArrayList<SanPhamDTO> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM SanPham WHERE TenSP LIKE ?",
                new String[]{"%" + tenSP + "%"}
        );

        while (c.moveToNext()) {

            SanPhamDTO sp = new SanPhamDTO();

            sp.setMaSP(c.getString(0));
            sp.setTenSP(c.getString(1));
            sp.setGiaBan(c.getDouble(2));
            sp.setSoLuong(c.getInt(3));
            sp.setBaoHanh(c.getString(4));
            sp.setMoTa(c.getString(5));
            sp.setHinhAnh(c.getString(6));
            sp.setMaLoai(c.getString(7));
            sp.setMaThuongHieu(c.getString(8));

            ds.add(sp);
        }

        c.close();
        db.close();

        return ds;
    }

    public ArrayList<SanPhamDTO> timTheoThuongHieu(String maTH) {
        ArrayList<SanPhamDTO> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM SanPham WHERE MaThuongHieu=?",
                new String[]{maTH}
        );

        while (c.moveToNext()) {

            SanPhamDTO sp = new SanPhamDTO();

            sp.setMaSP(c.getString(0));
            sp.setTenSP(c.getString(1));
            sp.setGiaBan(c.getDouble(2));
            sp.setSoLuong(c.getInt(3));
            sp.setBaoHanh(c.getString(4));
            sp.setMoTa(c.getString(5));
            sp.setHinhAnh(c.getString(6));
            sp.setMaLoai(c.getString(7));
            sp.setMaThuongHieu(c.getString(8));

            ds.add(sp);
        }

        c.close();
        db.close();

        return ds;
    }

    public ArrayList<SanPhamDTO> timTheoLoai(String maLoai) {
        ArrayList<SanPhamDTO> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM SanPham WHERE MaLoai=?",
                new String[]{maLoai}
        );

        while (c.moveToNext()) {

            SanPhamDTO sp = new SanPhamDTO();

            sp.setMaSP(c.getString(0));
            sp.setTenSP(c.getString(1));
            sp.setGiaBan(c.getDouble(2));
            sp.setSoLuong(c.getInt(3));
            sp.setBaoHanh(c.getString(4));
            sp.setMoTa(c.getString(5));
            sp.setHinhAnh(c.getString(6));
            sp.setMaLoai(c.getString(7));
            sp.setMaThuongHieu(c.getString(8));

            ds.add(sp);
        }

        c.close();
        db.close();

        return ds;
    }
    public boolean kiemTraTrungMa(String maSP) {
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT 1 FROM SanPham WHERE MaSP=?", new String[]{maSP});
        boolean tonTai = c.moveToFirst();
        c.close();
        db.close();
        return tonTai;

    }
    public SanPhamDTO LaySanPhamTheoMa(String maSP) {
        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM SanPham WHERE MaSP=?",
                new String[]{maSP}
        );

        SanPhamDTO sp = null;

        if (c.moveToFirst()) {
            sp = new SanPhamDTO();

            sp.setMaSP(c.getString(0));
            sp.setTenSP(c.getString(1));
            sp.setGiaBan(c.getDouble(2));
            sp.setSoLuong(c.getInt(3));
            sp.setBaoHanh(c.getString(4));
            sp.setMoTa(c.getString(5));
            sp.setHinhAnh(c.getString(6));
            sp.setMaLoai(c.getString(7));
            sp.setMaThuongHieu(c.getString(8));
        }
        c.close();
        db.close();

        return sp;
    }


}
