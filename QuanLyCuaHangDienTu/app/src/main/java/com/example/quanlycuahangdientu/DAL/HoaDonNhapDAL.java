package com.example.quanlycuahangdientu.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonNhapDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;

import java.util.ArrayList;

public class HoaDonNhapDAL {
    public DataHelper dataHelper;

    public HoaDonNhapDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    public ArrayList<HoaDonNhapDTO> getAllHoaDonNhap() {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<HoaDonNhapDTO> ds = new ArrayList<>();

        // Câu lệnh SQL: Lấy Tên NCC, Tên NV và tính SUM tổng tiền từ bảng chi tiết
        String sql =
                "SELECT hdn.MaHDN, " +
                        "hdn.NgayNhap, " +
                        "ncc.TenNCC, " +
                        "nv.HoTen, " +
                        "(SELECT SUM(ct.SoLuong * ct.DonGiaNhap) FROM ChiTietHoaDonNhap ct WHERE ct.MaHDN = hdn.MaHDN) as TongTien " +
                        "FROM HoaDonNhap hdn " +
                        "LEFT JOIN NhaCungCap ncc ON hdn.MaNCC = ncc.MaNCC " +
                        "LEFT JOIN NhanVien nv ON hdn.MaNV = nv.MaNV";

        Cursor c = db.rawQuery(sql, null);
        while (c.moveToNext()) {
            HoaDonNhapDTO hd = new HoaDonNhapDTO();
            hd.setMaHDN(c.getString(0));
            hd.setNgayNhap(c.getString(1));
            hd.setTenNCC(c.getString(2));      // Gán Tên NCC
            hd.setTenNhanVien(c.getString(3)); // Gán Tên NV
            hd.setTongTien(c.isNull(4) ? 0 : c.getDouble(4)); // Gán Tổng tiền đã tính
            ds.add(hd);
        }
        c.close();
        return ds;
    }

    public boolean themHoaDonNhapFull(HoaDonNhapDTO hdn, ArrayList<ChiTietHoaDonNhapDTO> dsChiTiet) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.beginTransaction(); // Bắt đầu giao dịch
        try {
            // 1. Thêm Hóa đơn chính
            ContentValues vHD = new ContentValues();
            vHD.put("MaHDN", hdn.getMaHDN());
            vHD.put("NgayNhap", hdn.getNgayNhap());
            vHD.put("TongTien", hdn.getTongTien());
            vHD.put("MaNCC", hdn.getMaNCC());
            vHD.put("MaNV", hdn.getMaNV());

            long resultHD = db.insert("HoaDonNhap", null, vHD);
            if (resultHD == -1) return false;

            // 2. Thêm danh sách Chi tiết
            for (ChiTietHoaDonNhapDTO ct : dsChiTiet) {
                ContentValues vCT = new ContentValues();
                vCT.put("MaHDN", hdn.getMaHDN());
                vCT.put("MaSP", ct.getMaSP());
                vCT.put("SoLuong", ct.getSoLuong());
                vCT.put("DonGiaNhap", ct.getDonGiaNhap());

                long resultCT = db.insert("ChiTietHoaDonNhap", null, vCT);
                if (resultCT == -1) return false;

                // 3. (Tùy chọn) Cập nhật kho: UPDATE SanPham SET SoLuong = SoLuong + ? WHERE MaSP = ?
                db.execSQL("UPDATE SanPham SET SoLuong = SoLuong + ? WHERE MaSP = ?",
                        new Object[]{ct.getSoLuong(), ct.getMaSP()});
            }

            db.setTransactionSuccessful(); // Đánh dấu thành công
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.endTransaction(); // Kết thúc giao dịch (nếu không có setTransactionSuccessful nó sẽ Rollback - hủy bỏ hết)
        }
    }

    // Lấy 1 hóa đơn theo Mã
    // Thêm vào file HoaDonNhapDAL.java
    public HoaDonNhapDTO getHoaDonByMa(String maHDN) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        HoaDonNhapDTO hd = null;
        // Câu lệnh JOIN để lấy tên từ bảng NCC và NV
        String sql = "SELECT hdn.MaHDN, hdn.NgayNhap, hdn.TongTien, ncc.TenNCC, nv.HoTen " +
                "FROM HoaDonNhap hdn " +
                "LEFT JOIN NhaCungCap ncc ON hdn.MaNCC = ncc.MaNCC " +
                "LEFT JOIN NhanVien nv ON hdn.MaNV = nv.MaNV " +
                "WHERE hdn.MaHDN = ?";

        Cursor c = db.rawQuery(sql, new String[]{maHDN});
        if (c.moveToFirst()) {
            hd = new HoaDonNhapDTO();
            hd.setMaHDN(c.getString(0));
            hd.setNgayNhap(c.getString(1));
            hd.setTongTien(c.getDouble(2));
            hd.setTenNCC(c.getString(3));      // Lấy tên NCC
            hd.setTenNhanVien(c.getString(4)); // Lấy tên NV
        }
        c.close();
        return hd;
    }

    public ArrayList<HoaDonNhapDTO> timKiemHoaDon(String keyword) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<HoaDonNhapDTO> ds = new ArrayList<>();

        // Câu lệnh SQL có thêm điều kiện WHERE để lọc theo Mã, Tên NCC hoặc Tên NV
        String sql = "SELECT hdn.MaHDN, hdn.NgayNhap, ncc.TenNCC, nv.HoTen, " +
                "(SELECT SUM(ct.SoLuong * ct.DonGiaNhap) FROM ChiTietHoaDonNhap ct WHERE ct.MaHDN = hdn.MaHDN) as TongTien " +
                "FROM HoaDonNhap hdn " +
                "LEFT JOIN NhaCungCap ncc ON hdn.MaNCC = ncc.MaNCC " +
                "LEFT JOIN NhanVien nv ON hdn.MaNV = nv.MaNV " +
                "WHERE hdn.MaHDN LIKE ? OR ncc.TenNCC LIKE ? OR nv.HoTen LIKE ?";

        String searchKeyword = "%" + keyword + "%";
        Cursor c = db.rawQuery(sql, new String[]{searchKeyword, searchKeyword, searchKeyword});

        while (c.moveToNext()) {
            HoaDonNhapDTO hd = new HoaDonNhapDTO();
            hd.setMaHDN(c.getString(0));
            hd.setNgayNhap(c.getString(1));
            hd.setTenNCC(c.getString(2));
            hd.setTenNhanVien(c.getString(3));
            hd.setTongTien(c.isNull(4) ? 0 : c.getDouble(4));
            ds.add(hd);
        }
        c.close();
        return ds;
    }


    // Lấy danh sách sản phẩm trong hóa đơn đó
    public ArrayList<ChiTietHoaDonNhapDTO> getChiTietByMa(String maHDN) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<ChiTietHoaDonNhapDTO> ds = new ArrayList<>();
        String sql = "SELECT ct.*, sp.TenSP FROM ChiTietHoaDonNhap ct " +
                "JOIN SanPham sp ON ct.MaSP = sp.MaSP WHERE ct.MaHDN = ?";
        Cursor c = db.rawQuery(sql, new String[]{maHDN});
        while (c.moveToNext()) {
            ChiTietHoaDonNhapDTO ct = new ChiTietHoaDonNhapDTO();
            ct.setMaHDN(c.getString(0));
            ct.setMaSP(c.getString(1));
            ct.setSoLuong(c.getInt(2));
            ct.setDonGiaNhap(c.getDouble(3));
            ct.setTenSP(c.getString(4)); // Cột 4 lấy từ JOIN SanPham
            ds.add(ct);
        }
        c.close();
        return ds;
    }

    // Thêm vào HoaDonNhapDAL.java

    public boolean xoaHoaDonNhapFull(String maHDN) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // 1. Lấy danh sách chi tiết để hoàn trả số lượng vào kho (giảm tồn kho vì đã xóa phiếu nhập)
            ArrayList<ChiTietHoaDonNhapDTO> dsChiTiet = getChiTietByMa(maHDN);
            for (ChiTietHoaDonNhapDTO ct : dsChiTiet) {
                db.execSQL("UPDATE SanPham SET SoLuong = SoLuong - ? WHERE MaSP = ?",
                        new Object[]{ct.getSoLuong(), ct.getMaSP()});
            }

            // 2. Xóa các dòng trong bảng ChiTietHoaDonNhap
            db.delete("ChiTietHoaDonNhap", "MaHDN = ?", new String[]{maHDN});

            // 3. Xóa dòng trong bảng HoaDonNhap
            int result = db.delete("HoaDonNhap", "MaHDN = ?", new String[]{maHDN});

            if (result > 0) {
                db.setTransactionSuccessful();
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        } finally {
            db.endTransaction();
        }
    }
}
