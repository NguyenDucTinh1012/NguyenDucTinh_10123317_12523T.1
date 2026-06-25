package com.example.quanlycuahangdientu.DAL;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class BaoCaoDAL {

    DataHelper dataHelper;

    public BaoCaoDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    // Tổng doanh thu
    public double getTongDoanhThu(String tuNgay, String denNgay) {

        SQLiteDatabase db = dataHelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT SUM(TongTien) FROM HoaDonBan WHERE NgayBan BETWEEN ? AND ?",
                new String[]{tuNgay, denNgay});

        if (c.moveToFirst()) {
            return c.getDouble(0);
        }

        return 0;
    }

    // Tổng hóa đơn
    public int getTongHoaDon(String tuNgay, String denNgay) {

        SQLiteDatabase db = dataHelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT COUNT(*) FROM HoaDonBan WHERE NgayBan BETWEEN ? AND ?",
                new String[]{tuNgay, denNgay});

        if (c.moveToFirst()) {
            return c.getInt(0);
        }

        return 0;
    }

    // Tổng sản phẩm bán
    public int getTongSanPham(String tuNgay, String denNgay) {

        SQLiteDatabase db = dataHelper.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT SUM(CT.SoLuong) " +
                        "FROM ChiTietHoaDonBan CT " +
                        "INNER JOIN HoaDonBan HDB ON CT.MaHDB = HDB.MaHDB " +
                        "WHERE HDB.NgayBan BETWEEN ? AND ?",
                new String[]{tuNgay, denNgay});

        if (c.moveToFirst()) {
            return c.getInt(0);
        }

        return 0;
    }
}