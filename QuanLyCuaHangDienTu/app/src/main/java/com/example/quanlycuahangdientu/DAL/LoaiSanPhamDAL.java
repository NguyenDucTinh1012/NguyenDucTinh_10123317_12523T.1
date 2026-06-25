package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.LoaiSanPhamDTO;

import java.util.ArrayList;

public class LoaiSanPhamDAL {
    private DataHelper datahelper;

    public LoaiSanPhamDAL(Context context) {
        datahelper = new DataHelper(context);
    }

    public ArrayList<LoaiSanPhamDTO> getAllLoaiSP() {
        ArrayList<LoaiSanPhamDTO> ds = new ArrayList<>();
        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM LoaiSanPham", null);

        while (c.moveToNext()) {
            LoaiSanPhamDTO lsp = new LoaiSanPhamDTO();

            lsp.setMaLoai(c.getString(
                    c.getColumnIndexOrThrow("MaLoai")));

            lsp.setTenLoai(c.getString(
                    c.getColumnIndexOrThrow("TenLoai")));

            lsp.setMoTa(c.getString(
                    c.getColumnIndexOrThrow("MoTa")));

            ds.add(lsp);
        }

        c.close();
        db.close();

        return ds;
    }

    public void ThemLoaiSP(LoaiSanPhamDTO lsp){
        SQLiteDatabase db =  datahelper.getWritableDatabase();
        db.execSQL("INSERT INTO LoaiSanPham VALUES(?,?,?)",
                new Object[]{lsp.getMaLoai(),lsp.getTenLoai(),lsp.getMoTa()});
        db.close();
    }
    public void SuaLoaiSP(LoaiSanPhamDTO lsp){
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("UPDATE LoaiSanPham SET TenLoai=?,MoTa=? WHERE MaLoai=?",
                new Object[]{lsp.getTenLoai(),lsp.getMoTa(),lsp.getMaLoai()});
        db.close();
    }
    public void XoaLoaiSP(String maLoai){
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("DELETE FROM LoaiSanPham WHERE MaLoai=?",
                new Object[]{maLoai});
        db.close();
    }
    public boolean kiemTraTrungMa(String maLoai){
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT 1 FROM LoaiSanPham WHERE MaLoai=?", new String[]{maLoai});
        boolean tonTai = c.moveToFirst();
        c.close();
        db.close();
        return tonTai;
    }
    public ArrayList<LoaiSanPhamDTO> timKiemLoaiSP(String tenLoai){
        ArrayList<LoaiSanPhamDTO> lsp = new ArrayList<>();
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM LoaiSanPham WHERE TenLoai LIKE ?", new String[]{"%"+tenLoai+"%"});
        while (c.moveToNext()){
            LoaiSanPhamDTO l = new LoaiSanPhamDTO();
            l.setMaLoai(c.getString(c.getColumnIndexOrThrow("MaLoai")));
            l.setTenLoai(c.getString(c.getColumnIndexOrThrow("TenLoai")));
            l.setMoTa(c.getString(c.getColumnIndexOrThrow("MoTa")));
            lsp.add(l);
        }
        c.close();
        db.close();
        return lsp;
    }

}
