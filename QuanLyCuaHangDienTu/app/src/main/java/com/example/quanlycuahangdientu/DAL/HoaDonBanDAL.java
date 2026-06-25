package com.example.quanlycuahangdientu.DAL;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;
import java.util.ArrayList;

public class HoaDonBanDAL {
    private DataHelper dataHelper;

    public HoaDonBanDAL(Context context) {
        dataHelper = new DataHelper(context);
    }

    // 1. Lấy toàn bộ danh sách hóa đơn bán (có JOIN để lấy tên KH và NV)
    public ArrayList<HoaDonBanDTO> getAllHoaDonBan() {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<HoaDonBanDTO> ds = new ArrayList<>();

        // Sử dụng SUBQUERY để tính tổng tiền từ bảng ChiTietHoaDonBan
        String sql = "SELECT hdb.MaHDB, hdb.NgayBan, kh.HoTen, nv.HoTen, " +
                "(SELECT SUM(ct.SoLuong * ct.DonGia) FROM ChiTietHoaDonBan ct WHERE ct.MaHDB = hdb.MaHDB) as TongTien " +
                "FROM HoaDonBan hdb " +
                "LEFT JOIN KhachHang kh ON hdb.MaKH = kh.MaKH " +
                "LEFT JOIN NhanVien nv ON hdb.MaNV = nv.MaNV";

        Cursor c = db.rawQuery(sql, null);
        while (c.moveToNext()) {
            HoaDonBanDTO hdb = new HoaDonBanDTO();
            hdb.setMaHDB(c.getString(0));
            hdb.setNgayBan(c.getString(1));
            hdb.setTenKhachHang(c.getString(2)); // Tên KH
            hdb.setTenNhanVien(c.getString(3));  // Tên NV

            // Nếu hóa đơn chưa có chi tiết, SUM sẽ trả về null, ta gán là 0
            hdb.setTongTien(c.isNull(4) ? 0 : c.getDouble(4));

            ds.add(hdb);
        }
        c.close();
        return ds;
    }

    // 2. Hàm Lưu Hóa đơn và Chi tiết (Sử dụng Transaction)
    public boolean themHoaDonBanFull(HoaDonBanDTO hdb, ArrayList<ChiTietHoaDonBanDTO> dsChiTiet) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // Lưu hóa đơn chính
            ContentValues vHDB = new ContentValues();
            vHDB.put("MaHDB", hdb.getMaHDB());
            vHDB.put("NgayBan", hdb.getNgayBan());
            vHDB.put("TongTien", hdb.getTongTien());
            vHDB.put("MaKH", hdb.getMaKH());
            vHDB.put("MaNV", hdb.getMaNV());
            db.insert("HoaDonBan", null, vHDB);

            // Lưu chi tiết và TRỪ KHO
            for (ChiTietHoaDonBanDTO ct : dsChiTiet) {
                ContentValues vCT = new ContentValues();
                vCT.put("MaHDB", hdb.getMaHDB());
                vCT.put("MaSP", ct.getMaSP());
                vCT.put("SoLuong", ct.getSoLuong());
                vCT.put("DonGia", ct.getDonGia());
                db.insert("ChiTietHoaDonBan", null, vCT);

                // QUAN TRỌNG: Bán hàng thì trừ số lượng tồn kho
                db.execSQL("UPDATE SanPham SET SoLuong = SoLuong - ? WHERE MaSP = ?",
                        new Object[]{ct.getSoLuong(), ct.getMaSP()});
            }

            db.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.endTransaction();
        }
    }
    // 1. Lấy thông tin hóa đơn kèm khách hàng
    public HoaDonBanDTO getHoaDonByMa(String maHDB) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        HoaDonBanDTO hdb = null;

        String sql =
                "SELECT hdb.MaHDB, hdb.NgayBan, kh.HoTen, nv.HoTen, " +
                        "kh.SoDienThoai, kh.DiaChi " +
                        "FROM HoaDonBan hdb " +
                        "LEFT JOIN KhachHang kh ON hdb.MaKH = kh.MaKH " +
                        "LEFT JOIN NhanVien nv ON hdb.MaNV = nv.MaNV " +
                        "WHERE hdb.MaHDB = ?";

        Cursor c = db.rawQuery(sql, new String[]{maHDB});

        try {
            if (c.moveToFirst()) {
                hdb = new HoaDonBanDTO();

                hdb.setMaHDB(nullSafe(c.getString(0)));
                hdb.setNgayBan(nullSafe(c.getString(1)));
                hdb.setTenKhachHang(
                        c.getString(2) != null ? c.getString(2) : "Khách vãng lai"
                );
                hdb.setTenNhanVien(
                        c.getString(3) != null ? c.getString(3) : "Không xác định"
                );

                hdb.setMaKH(nullSafe(c.getString(4))); // SDT
                hdb.setMaNV(nullSafe(c.getString(5))); // Địa chỉ
            }
        } finally {
            c.close();
        }

        return hdb;
    }
    private String nullSafe(String s) {
        return s == null ? "" : s;
    }
    // 2. Lấy danh sách sản phẩm trong hóa đơn
    public ArrayList<ChiTietHoaDonBanDTO> getChiTietByMa(String maHDB) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<ChiTietHoaDonBanDTO> ds = new ArrayList<>();

        String sql =
                "SELECT ct.MaSP, sp.TenSP, ct.SoLuong, ct.DonGia " +
                        "FROM ChiTietHoaDonBan ct " +
                        "JOIN SanPham sp ON ct.MaSP = sp.MaSP " +
                        "WHERE ct.MaHDB = ?";

        Cursor c = db.rawQuery(sql, new String[]{maHDB});

        try {
            while (c.moveToNext()) {
                ChiTietHoaDonBanDTO ct = new ChiTietHoaDonBanDTO();

                ct.setMaSP(nullSafe(c.getString(0)));
                ct.setTenSP(nullSafe(c.getString(1)));
                ct.setSoLuong(c.getInt(2));
                ct.setDonGia(c.getDouble(3));

                ds.add(ct);
            }
        } finally {
            c.close();
        }

        return ds;
    }

    public ArrayList<HoaDonBanDTO> timKiem(String tuKhoa) {
        SQLiteDatabase db = dataHelper.getReadableDatabase();
        ArrayList<HoaDonBanDTO> ds = new ArrayList<>();
        String sql =
                "SELECT hdb.MaHDB, hdb.NgayBan, kh.HoTen, nv.HoTen, " +
                        "(SELECT SUM(ct.SoLuong * ct.DonGia) FROM ChiTietHoaDonBan ct WHERE ct.MaHDB = hdb.MaHDB) as TongTien " +
                        "FROM HoaDonBan hdb " +
                        "LEFT JOIN KhachHang kh ON hdb.MaKH = kh.MaKH " +
                        "LEFT JOIN NhanVien nv ON hdb.MaNV = nv.MaNV " +
                        "WHERE hdb.MaHDB LIKE ? OR kh.HoTen LIKE ? OR nv.HoTen LIKE ?";
        Cursor c = db.rawQuery(sql, new String[]{"%" + tuKhoa + "%", "%" + tuKhoa + "%", "%" + tuKhoa + "%"});
        while (c.moveToNext()) {
            HoaDonBanDTO hdb = new HoaDonBanDTO();
            hdb.setMaHDB(c.getString(0));
            hdb.setNgayBan(c.getString(1));
            hdb.setTenKhachHang(c.getString(2));
            hdb.setTenNhanVien(c.getString(3));
            hdb.setTongTien(c.isNull(4) ? 0 : c.getDouble(4));
            ds.add(hdb);
        }
        c.close();
        return ds;
        }

    public boolean XoaHDB(String maHDB) {
        SQLiteDatabase db = dataHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            // 1. Lấy danh sách chi tiết để hoàn trả số lượng vào kho (giảm tồn kho vì đã xóa phiếu nhập)
            ArrayList<ChiTietHoaDonBanDTO> dsChiTiet = getChiTietByMa(maHDB);
            for (ChiTietHoaDonBanDTO ct : dsChiTiet) {
                db.execSQL("UPDATE SanPham SET SoLuong = SoLuong + ? WHERE MaSP = ?",
                        new Object[]{ct.getSoLuong(), ct.getMaSP()});
            }
            // 2. Xóa các dòng trong bảng ChiTietHoaDonBan
            db.delete("ChiTietHoaDonBan", "MaHDB = ?", new String[]{maHDB});
            // 3. Xóa dòng trong bảng HoaDonBan
            int result = db.delete("HoaDonBan", "MaHDB = ?", new String[]{maHDB});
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