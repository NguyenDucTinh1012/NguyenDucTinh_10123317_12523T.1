package com.example.quanlycuahangdientu.BUS;

import android.content.Context;

import com.example.quanlycuahangdientu.DAL.NhaCungCapDAL;
import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;

import java.util.ArrayList;

public class NhaCungCapBUS {
    public NhaCungCapDAL nhaCungCapDAL;
    public NhaCungCapBUS(Context context) {
        nhaCungCapDAL = new NhaCungCapDAL(context);
    }
    public ArrayList<NhaCungCapDTO> LayDanhSachNhaCungCap() {
        return nhaCungCapDAL.LayDanhSachNhaCungCap();
    }
    public void ThemNhaCungCap(NhaCungCapDTO ncc) {
        nhaCungCapDAL.ThemNhaCungCap(ncc);
    }
    public void SuaNhaCungCap(NhaCungCapDTO ncc) {
        nhaCungCapDAL.SuaNhaCungCap(ncc);
    }
    public void XoaNhaCungCap(String maNCC) {
        nhaCungCapDAL.XoaNhaCungCap(maNCC);
    }
    public ArrayList<NhaCungCapDTO> timKiemNhaCungCap(String ten){
        return nhaCungCapDAL.timKiemNhaCungCap(ten);
    }
    public boolean KiemTraTrungMa(String maNCC) {
        return nhaCungCapDAL.kiemTratrungMa(maNCC);
    }
    public NhaCungCapDTO LayNhaCungCapTheoMa(String maNCC){
        return nhaCungCapDAL.LayNhaCungCapTheoMa(maNCC);
    }
}
