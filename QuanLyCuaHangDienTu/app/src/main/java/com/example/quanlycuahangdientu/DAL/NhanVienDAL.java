package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.NhanVienDTO;

import java.util.ArrayList;

public class NhanVienDAL {

    private DataHelper dataHelper;

    public NhanVienDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    public ArrayList<NhanVienDTO> getAllNhanVien() {
        ArrayList<NhanVienDTO> ds = new ArrayList<>();

        SQLiteDatabase db = dataHelper.getReadableDatabase();

        String sql =
                "SELECT nv.MaNV, nv.Anh, nv.HoTen, tk.VaiTro " +
                        "FROM NhanVien nv " +
                        "INNER JOIN TaiKhoan tk " +
                        "ON nv.TenDangNhap = tk.TenDangNhap";

        Cursor c = db.rawQuery(sql, null);

        while (c.moveToNext()) {

            NhanVienDTO nv = new NhanVienDTO();

            nv.setMaNV(
                    c.getString(c.getColumnIndexOrThrow("MaNV")));

            nv.setAnh(
                    c.getString(c.getColumnIndexOrThrow("Anh")));

            nv.setHoTen(
                    c.getString(c.getColumnIndexOrThrow("HoTen")));

            nv.setVaiTro(
                    c.getString(c.getColumnIndexOrThrow("VaiTro")));

            ds.add(nv);
        }

        c.close();
        db.close();

        return ds;
    }

    public void ThemNhanVien(NhanVienDTO nv) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("INSERT INTO NhanVien VALUES(?,?,?,?,?,?,?)",
                new Object[]{
                        nv.getMaNV(),
                        nv.getAnh(),
                        nv.getHoTen(),
                        nv.getSoDienThoai(),
                        nv.getQueQuan(),
                        nv.getEmail(),
                        nv.getTenDangNhap()
                });
        db.close();
    }

    public void SuaNhanVien(NhanVienDTO nv) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("UPDATE NhanVien SET Anh=?,HoTen=?,SoDienThoai=?,QueQuan=?,Email=?,TenDangNhap=? WHERE MaNV=?",
                new Object[]{
                        nv.getAnh(),
                        nv.getHoTen(),
                        nv.getSoDienThoai(),
                        nv.getQueQuan(),
                        nv.getEmail(),
                        nv.getTenDangNhap(),
                        nv.getMaNV()
                });
        db.close();
    }
    public void XoaNhanVien(String maNV) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.execSQL("DELETE FROM NhanVien WHERE MaNV=?",
                new Object[]{maNV});
        db.close();
    }

    public ArrayList<String> timKiemNhanVien(String ten){
        ArrayList<String> ds = new ArrayList<>();
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM NhanVien WHERE HoTen LIKE ?",
                new String[]{"%" + ten + "%"}
        );
        while (c.moveToNext()) {
            String maNV = c.getString(c.getColumnIndexOrThrow("MaNV"));
            String anh = c.getString(c.getColumnIndexOrThrow("Anh"));
            String hoTen = c.getString(c.getColumnIndexOrThrow("HoTen"));

        }
        c.close();
        db.close();
        return ds;
    }
    public NhanVienDTO getNhanVienByMa(String maNV) {

        SQLiteDatabase db = dataHelper.getReadableDatabase();

        String sql =
                "SELECT nv.*, tk.VaiTro " +
                        "FROM NhanVien nv " +
                        "INNER JOIN TaiKhoan tk " +
                        "ON nv.TenDangNhap = tk.TenDangNhap " +
                        "WHERE nv.MaNV=?";

        Cursor c = db.rawQuery(sql, new String[]{maNV});

        NhanVienDTO nv = null;

        if (c.moveToFirst()) {

            nv = new NhanVienDTO();

            nv.setMaNV(c.getString(c.getColumnIndexOrThrow("MaNV")));
            nv.setAnh(c.getString(c.getColumnIndexOrThrow("Anh")));
            nv.setHoTen(c.getString(c.getColumnIndexOrThrow("HoTen")));
            nv.setSoDienThoai(c.getString(c.getColumnIndexOrThrow("SoDienThoai")));
            nv.setQueQuan(c.getString(c.getColumnIndexOrThrow("QueQuan")));
            nv.setEmail(c.getString(c.getColumnIndexOrThrow("Email")));
            nv.setTenDangNhap(c.getString(c.getColumnIndexOrThrow("TenDangNhap")));
        }
        c.close();
        db.close();

        return nv;
    }
    public boolean kiemTratrungMa(String ma){
        SQLiteDatabase db = dataHelper.getReadableDatabase();
    Cursor c = db.rawQuery("SELECT 1 FROM NhanVien WHERE MaNV=?", new String[]{ma});
    boolean tonTai = c.moveToFirst();
    c.close();
    db.close();
    return tonTai;
    }
    public NhanVienDTO getNhanVienByTenDangNhap(String tenDangNhap) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        String sql = "SELECT * FROM NhanVien WHERE TenDangNhap=?";
        Cursor c = db.rawQuery(sql, new String[]{tenDangNhap});
        NhanVienDTO nv = null;
        if (c.moveToFirst()) {
            nv = new NhanVienDTO();
            nv.setMaNV(c.getString(c.getColumnIndexOrThrow("MaNV")));
            nv.setAnh(c.getString(c.getColumnIndexOrThrow("Anh")));
            nv.setHoTen(c.getString(c.getColumnIndexOrThrow("HoTen")));
            nv.setSoDienThoai(c.getString(c.getColumnIndexOrThrow("SoDienThoai")));
            nv.setQueQuan(c.getString(c.getColumnIndexOrThrow("QueQuan")));
            nv.setEmail(c.getString(c.getColumnIndexOrThrow("Email")));
            nv.setTenDangNhap(c.getString(c.getColumnIndexOrThrow("TenDangNhap")));
        }
        c.close();
        db.close();
        return nv;
    }

}
