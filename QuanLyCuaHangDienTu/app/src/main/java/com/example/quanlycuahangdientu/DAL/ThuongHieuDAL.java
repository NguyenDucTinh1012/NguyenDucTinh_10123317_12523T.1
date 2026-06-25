package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.ThuongHieuDTO;

import java.util.ArrayList;

public class ThuongHieuDAL {
    public DataHelper dataHelper;

    public ThuongHieuDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    public ArrayList<ThuongHieuDTO> getAllThuongHieu() {
        ArrayList<ThuongHieuDTO> ds = new ArrayList<>();
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT*FROM ThuongHieu", null);
        while (c.moveToNext()) {
            ThuongHieuDTO th = new ThuongHieuDTO();
            th.setMaThuongHieu(c.getString(c.getColumnIndexOrThrow("MaThuongHieu")));
            th.setTenThuongHieu(c.getString(c.getColumnIndexOrThrow("TenThuongHieu")));
            th.setMoTa(c.getString(c.getColumnIndexOrThrow("MoTa")));
            ds.add(th);
        }
        c.close();
        db.close();
        return ds;
    }

    public void ThemThuongHieu(ThuongHieuDTO th) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        db.execSQL("INSERT INTO ThuongHieu VALUES(?,?,?)",
                new Object[]{th.getMaThuongHieu(), th.getTenThuongHieu(), th.getMoTa()});
        db.close();
    }

    public void SuaThuongHieu(ThuongHieuDTO th) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        db.execSQL("UPDATE ThuongHieu SET TenThuongHieu=?,MoTa=? WHERE MaThuongHieu=?",
                new Object[]{th.getTenThuongHieu(), th.getMoTa(), th.getMaThuongHieu()});
        db.close();
    }

    public void XoaThuongHieu(String ma) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        db.execSQL("DELETE FROM ThuongHieu WHERE MaThuongHieu=?",
                new Object[]{ma});
        db.close();
    }

    public boolean kiemTraTrungMa(String ma) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT 1 FROM ThuongHieu WHERE MaThuongHieu=?", new String[]{ma});
        boolean tonTai = c.moveToFirst();
        c.close();
        db.close();
        return tonTai;
    }

    public ArrayList<ThuongHieuDTO> timKiemThuongHieu(String ten) {
        ArrayList<ThuongHieuDTO> ds = new ArrayList<>();
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM ThuongHieu WHERE TenThuongHieu LIKE ?", new String[]{"%" + ten + "%"});
        while (c.moveToNext()) {
            ThuongHieuDTO th = new ThuongHieuDTO();
            th.setMaThuongHieu(c.getString(c.getColumnIndexOrThrow("MaThuongHieu")));
            th.setTenThuongHieu(c.getString(c.getColumnIndexOrThrow("TenThuongHieu")));
            th.setMoTa(c.getString(c.getColumnIndexOrThrow("MoTa")));
            ds.add(th);
        }
        c.close();
        db.close();
        return ds;
    }

}
