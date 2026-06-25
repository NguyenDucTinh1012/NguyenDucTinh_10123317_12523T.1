package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;

import java.util.ArrayList;

public class NhaCungCapDAL {
    public DataHelper dataHelper;

    public NhaCungCapDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    public ArrayList<NhaCungCapDTO> LayDanhSachNhaCungCap() {
        ArrayList<NhaCungCapDTO> ds = new ArrayList<>();
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM NhaCungCap", null);
        while (cursor.moveToNext()) {
            NhaCungCapDTO ncc = new NhaCungCapDTO();

            // Bạn phải dùng hàm set để gán giá trị cho từng thuộc tính
            ncc.setMaNCC(cursor.getString(0));
            ncc.setTenNCC(cursor.getString(1));
            ncc.setDiaChi(cursor.getString(2));
            ncc.setSoDienThoai(cursor.getString(3));
            ncc.setEmail(cursor.getString(4));
            ncc.setNguoiDaiDien(cursor.getString(5));
            ncc.setMaSoThue(cursor.getString(6));
            ncc.setTrangThai(cursor.getString(7));
            ncc.setGhiChu(cursor.getString(8));

            ds.add(ncc); // Sau khi gán xong mới add vào danh sách
        }
        cursor.close();
        db.close();
        return ds;
    }

    public void ThemNhaCungCap(NhaCungCapDTO ncc) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("INSERT INTO NhaCungCap VALUES(?,?,?,?,?,?,?,?,?)", new Object[]{
                ncc.getMaNCC(),
                ncc.getTenNCC(),
                ncc.getDiaChi(),
                ncc.getSoDienThoai(),
                ncc.getEmail(),
                ncc.getNguoiDaiDien(),
                ncc.getMaSoThue(),
                ncc.getTrangThai(),
                ncc.getGhiChu()
        });
        db.close();
    }

    public void SuaNhaCungCap(NhaCungCapDTO ncc) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("UPDATE NhaCungCap SET TenNCC=?,DiaChi=?,SoDienThoai=?,Email=?,NguoiDaiDien=?,MaSoThue=?,TrangThai=?,GhiChu=? WHERE MaNCC=?", new Object[]{
                ncc.getTenNCC(),
                ncc.getDiaChi(),
                ncc.getSoDienThoai(),
                ncc.getEmail(),
                ncc.getNguoiDaiDien(),
                ncc.getMaSoThue(),
                ncc.getTrangThai(),
                ncc.getGhiChu(),
                ncc.getMaNCC()

        });
        db.close();

    }
    public void XoaNhaCungCap(String maNCC) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("DELETE FROM NhaCungCap WHERE MaNCC=?", new Object[]{maNCC});
        db.close();
    }
    public ArrayList<NhaCungCapDTO> timKiemNhaCungCap(String ten){
        ArrayList<NhaCungCapDTO> ds = new ArrayList<>();
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM NhaCungCap WHERE TenNCC LIKE ?",
                new String[]{"%" + ten + "%"}
        );
        while (cursor.moveToNext()) {
            NhaCungCapDTO ncc = new NhaCungCapDTO();

            // Bạn phải dùng hàm set để gán giá trị cho từng thuộc tính
            ncc.setMaNCC(cursor.getString(0));
            ncc.setTenNCC(cursor.getString(1));
            ncc.setDiaChi(cursor.getString(2));
            ncc.setSoDienThoai(cursor.getString(3));
            ncc.setEmail(cursor.getString(4));
            ncc.setNguoiDaiDien(cursor.getString(5));
            ncc.setMaSoThue(cursor.getString(6));
            ncc.setTrangThai(cursor.getString(7));
            ncc.setGhiChu(cursor.getString(8));

            ds.add(ncc); // Sau khi gán xong mới add vào danh sách
        }
        cursor.close();
        db.close();
        return ds;
    }

    public boolean kiemTratrungMa(String ma){
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT 1 FROM NhaCungCap WHERE MaNCC=?", new String[]{ma});
        boolean tonTai = c.moveToFirst();
        c.close();
        db.close();
        return tonTai;
    }

    public NhaCungCapDTO LayNhaCungCapTheoMa(String maNCC){
        SQLiteDatabase db = dataHelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM NhaCungCap WHERE MaNCC=?",
                new String[]{maNCC}
        );

        NhaCungCapDTO ncc = null;

        if(c.moveToFirst()){
            ncc = new NhaCungCapDTO();

            ncc.setMaNCC(c.getString(0));
            ncc.setTenNCC(c.getString(1));
            ncc.setDiaChi(c.getString(2));
            ncc.setSoDienThoai(c.getString(3));
            ncc.setEmail(c.getString(4));
            ncc.setNguoiDaiDien(c.getString(5));
            ncc.setMaSoThue(c.getString(6));
            ncc.setTrangThai(c.getString(7));
            ncc.setGhiChu(c.getString(8));
        }

        c.close();
        db.close();

        return ncc;
    }

}
