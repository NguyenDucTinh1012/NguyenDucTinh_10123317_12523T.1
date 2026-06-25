package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.TaiKhoanDTO;

import java.util.ArrayList;

public class taiKhoanDAL {
    private DataHelper datahelper;

    public taiKhoanDAL(Context context) {
        datahelper = new DataHelper(context);
    }

    public void themTaiKhoan(TaiKhoanDTO tk) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("INSERT INTO TaiKhoan VALUES(?,?,?)",
                new Object[]{
                        tk.getTenDangNhap(),
                        tk.getMatKhau(),
                        tk.getVaiTro()
                });
        db.close();
    }

    public void suaTaiKhoan(TaiKhoanDTO tk) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("UPDATE TaiKhoan SET MatKhau=?,VaiTro=? WHERE TenDangNhap=?",
                new Object[]{
                        tk.getMatKhau(),
                        tk.getVaiTro(),
                        tk.getTenDangNhap()
                });
        db.close();
    }

    public void xoaTaiKhoan(String tenDangNhap) {
        SQLiteDatabase db = datahelper.getWritableDatabase();
        db.execSQL("DELETE FROM TaiKhoan WHERE TenDangNhap=?",
                new Object[]{tenDangNhap});
        db.close();
    }

    public ArrayList<String> layTatCaTaiKhoan() {

        ArrayList<String> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM TaiKhoan", null);
        ds.add(String.format(
                "%-25s %-25s %-25s",
                "Tên ĐN",
                "Mật khẩu",
                "Vai trò"
        ));
        ds.add("----------------------------------------------------------------------------------");
        while (c.moveToNext()) {

            String tenDangNhap =
                    c.getString(c.getColumnIndexOrThrow("TenDangNhap"));

            String matKhau =
                    c.getString(c.getColumnIndexOrThrow("MatKhau"));

            String vaiTro =
                    c.getString(c.getColumnIndexOrThrow("VaiTro"));

            ds.add(String.format(
                    "%-27s %-27s %-27s",
                    tenDangNhap,
                    matKhau,
                    vaiTro
            ));
        }

        c.close();
        db.close();

        return ds;
    }

    public ArrayList<String> timKiem(String tenDangNhap) {

        ArrayList<String> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM TaiKhoan WHERE TenDangNhap LIKE ?",
                new String[]{"%" + tenDangNhap + "%"}
        );

        while (c.moveToNext()) {

            String tenDN =
                    c.getString(c.getColumnIndexOrThrow("TenDangNhap"));

            String matKhau =
                    c.getString(c.getColumnIndexOrThrow("MatKhau"));

            String vaiTro =
                    c.getString(c.getColumnIndexOrThrow("VaiTro"));

            ds.add(
                    tenDN +
                            "\t\t" +
                            matKhau +
                            "\t\t" +
                            vaiTro
            );
        }

        c.close();
        db.close();

        return ds;
    }

    public ArrayList<String> timKiemTheoVaiTro(String vaiTro) {

        ArrayList<String> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM TaiKhoan WHERE VaiTro LIKE ?",
                new String[]{"%" + vaiTro + "%"}
        );

        while (c.moveToNext()) {

            String tenDN =
                    c.getString(c.getColumnIndexOrThrow("TenDangNhap"));

            String matKhau =
                    c.getString(c.getColumnIndexOrThrow("MatKhau"));

            String vt =
                    c.getString(c.getColumnIndexOrThrow("VaiTro"));

            ds.add(
                    tenDN +
                            "\t\t" +
                            matKhau +
                            "\t\t" +
                            vt
            );
        }

        c.close();
        db.close();

        return ds;
    }

    public boolean KiemTraTrungMa(String tenDangNhap) {
        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT 1 FROM TaiKhoan WHERE TenDangNhap=? LIMIT 1",
                new String[]{tenDangNhap});

        boolean tonTai = c.moveToFirst();

        c.close();
        db.close();

        return tonTai;
    }


    public TaiKhoanDTO dangNhap(String user, String pass) {
        SQLiteDatabase db = datahelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM TaiKhoan WHERE TenDangNhap=? AND MatKhau=?",
                new String[]{user, pass});
        if (c.moveToFirst()) {

            TaiKhoanDTO tk = new TaiKhoanDTO();

            tk.setTenDangNhap(
                    c.getString(
                            c.getColumnIndexOrThrow("TenDangNhap")));

            tk.setMatKhau(
                    c.getString(
                            c.getColumnIndexOrThrow("MatKhau")));

            tk.setVaiTro(
                    c.getString(
                            c.getColumnIndexOrThrow("VaiTro")));

            c.close();

            return tk;
        }

        c.close();

        return null;
    }
    public ArrayList<String> getDanhSachTaiKhoan() {

        ArrayList<String> ds = new ArrayList<>();

        SQLiteDatabase db = datahelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT TenDangNhap FROM TaiKhoan",
                null);

        while(c.moveToNext()){

            ds.add(
                    c.getString(
                            c.getColumnIndexOrThrow("TenDangNhap")));
        }

        c.close();
        db.close();

        return ds;
    }
}
