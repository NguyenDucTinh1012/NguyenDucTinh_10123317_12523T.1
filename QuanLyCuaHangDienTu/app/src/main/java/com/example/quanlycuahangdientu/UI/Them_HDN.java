package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.quanlycuahangdientu.Adapter.ChiTietHoaDonNhapAdapter;
import com.example.quanlycuahangdientu.Adapter.HoaDonNhapAdapter;
import com.example.quanlycuahangdientu.BUS.HoaDonNhapBUS;
import com.example.quanlycuahangdientu.BUS.NhaCungCapBUS;
import com.example.quanlycuahangdientu.BUS.NhanVienBUS;
import com.example.quanlycuahangdientu.BUS.SanPhamBUS;
import com.example.quanlycuahangdientu.DAL.HoaDonNhapDAL;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonNhapDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;
import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;
import com.example.quanlycuahangdientu.DTO.NhanVienDTO;
import com.example.quanlycuahangdientu.DTO.SanPhamDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityThemHdnBinding;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class Them_HDN extends AppCompatActivity {
    private ActivityThemHdnBinding binding;

    private NhaCungCapBUS nccBUS;
    private NhanVienBUS nvBUS;
    private SanPhamBUS spBUS;
    private HoaDonNhapBUS hdnBUS; // Thêm DAL để lưu

    private ArrayList<NhaCungCapDTO> dsNCC;
    private ArrayList<NhanVienDTO> dsNV;
    private ArrayList<SanPhamDTO> dsSP;

    private ArrayList<ChiTietHoaDonNhapDTO> dsChiTiet;
    private ChiTietHoaDonNhapAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityThemHdnBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initData();
        loadSpinners();
        SuKien();
    }

    private void initData() {
        nccBUS = new NhaCungCapBUS(this);
        nvBUS = new NhanVienBUS(this);
        spBUS = new SanPhamBUS(this);
        hdnBUS = new HoaDonNhapBUS(this);

        dsChiTiet = new ArrayList<>();
        adapter = new ChiTietHoaDonNhapAdapter(this, dsChiTiet);
        binding.rvChiTietHDN.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChiTietHDN.setAdapter(adapter);

        // XỬ LÝ NÚT XÓA Ở ĐÂY
        adapter.setOnItemClickListener(position -> {
            dsChiTiet.remove(position);
            adapter.notifyItemRemoved(position);
            adapter.notifyItemRangeChanged(position, dsChiTiet.size());
            tinhTongTien(); // Tính lại tổng tiền sau khi xóa
            Toast.makeText(this, " Đã xóa sản phẩm", Toast.LENGTH_SHORT).show();
        });

        binding.rvChiTietHDN.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChiTietHDN.setAdapter(adapter);
    }

    private void SuKien() {
        Luu();
        ThemVaoDanSach();
        LamMoi();


    }




    private void ThemVaoDanSach() {
        binding.btnThemSP.setOnClickListener(v -> {
            String soLuongStr = binding.edtSoLuong.getText().toString().trim();
            String donGiaStr = binding.edtDonGiaNhap.getText().toString().trim();

            if(soLuongStr.isEmpty() || donGiaStr.isEmpty()){
                Toast.makeText(this, "Nhập đầy đủ số lượng và đơn giá", Toast.LENGTH_SHORT).show();
                return;
            }

            // SỬA TẠI ĐÂY: Lấy vị trí được chọn
            int position = binding.spSanPham.getSelectedItemPosition();
            if (position < 0 || dsSP == null) return;

            // Lấy DTO từ danh sách gốc bằng vị trí
            SanPhamDTO sp = dsSP.get(position);

            ChiTietHoaDonNhapDTO ct = new ChiTietHoaDonNhapDTO();
            ct.setMaSP(sp.getMaSP());
            ct.setTenSP(sp.getTenSP());
            ct.setSoLuong(Integer.parseInt(soLuongStr));
            ct.setDonGiaNhap(Double.parseDouble(donGiaStr));

            // Logic cộng dồn nếu trùng sản phẩm
            boolean daTonTai = false;
            for (ChiTietHoaDonNhapDTO item : dsChiTiet) {
                if (item.getMaSP().equals(ct.getMaSP())) {
                    item.setSoLuong(item.getSoLuong() + ct.getSoLuong());
                    daTonTai = true;
                    break;
                }
            }

            if (!daTonTai) {
                dsChiTiet.add(ct);
            }

            adapter.notifyDataSetChanged();
            tinhTongTien();

            binding.edtSoLuong.setText("");
            binding.edtDonGiaNhap.setText("");
        });
    }
    private void tinhTongTien() {
        double tong = 0;
        for (ChiTietHoaDonNhapDTO ct : dsChiTiet) {
            tong += ct.getSoLuong() * ct.getDonGiaNhap();
        }
        DecimalFormat df = new DecimalFormat("###,###,###");
        binding.tvTongTien.setText(df.format(tong) + " VNĐ");
    }

    private void Luu() {
        binding.btnLuu.setOnClickListener(v -> {
            if (dsChiTiet.isEmpty()) {
                Toast.makeText(this, "Vui lòng thêm sản phẩm vào danh sách", Toast.LENGTH_SHORT).show();
                return;
            }

            // 1. Tự sinh mã HDN ngẫu nhiên
            String maHDN = "HDN" + System.currentTimeMillis() % 10000;

            // 2. Lấy ngày hiện tại
            String ngayNhap = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss",
                    java.util.Locale.getDefault()).format(new java.util.Date());

            HoaDonNhapDTO hdn = new HoaDonNhapDTO();
            hdn.setMaHDN(maHDN);
            hdn.setNgayNhap(ngayNhap);

            // Lấy MaNCC và MaNV từ Spinner
            if (!dsNCC.isEmpty()) hdn.setMaNCC(dsNCC.get(binding.spNhaCungCap.getSelectedItemPosition()).getMaNCC());
            if (!dsNV.isEmpty()) hdn.setMaNV(dsNV.get(binding.spNhanVien.getSelectedItemPosition()).getMaNV());

            // Tính tổng tiền
            double tong = 0;
            for (ChiTietHoaDonNhapDTO ct : dsChiTiet) tong += ct.getSoLuong() * ct.getDonGiaNhap();
            hdn.setTongTien(tong);

            // Gọi DAL để lưu (Transaction)
            HoaDonNhapDAL hdnDAL = new HoaDonNhapDAL(this);
            if (hdnDAL.themHoaDonNhapFull(hdn, dsChiTiet)) {
                Toast.makeText(this, "Lưu thành công! Mã: " + maHDN, Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(this, "Lỗi khi lưu vào Database", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void LamMoi() {
        dsChiTiet.clear();
        adapter.notifyDataSetChanged();
        binding.tvTongTien.setText("0 VNĐ");
        binding.edtSoLuong.setText("");
        binding.edtDonGiaNhap.setText("");
        Toast.makeText(this, "Đã làm mới danh sách", Toast.LENGTH_SHORT).show();
    }

    private void loadSpinners() {
        loadNhaCungCap();
        loadNhanVien();
        loadSanPham();
    }

    private void loadNhaCungCap() {
        dsNCC = nccBUS.LayDanhSachNhaCungCap();
        ArrayList<String> tenNCC = new ArrayList<>();
        for (NhaCungCapDTO n : dsNCC) tenNCC.add(n.getTenNCC());
        ArrayAdapter<String> adapterNCC = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenNCC);
        binding.spNhaCungCap.setAdapter(adapterNCC);
    }

    private void loadNhanVien() {
        dsNV = nvBUS.getAllNhanVien();
        ArrayList<String> tenNV = new ArrayList<>();
        for (NhanVienDTO n : dsNV) tenNV.add(n.getHoTen());
        ArrayAdapter<String> adapterNV = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenNV);
        binding.spNhanVien.setAdapter(adapterNV);
    }

    private void loadSanPham() {
        dsSP = spBUS.getAllSanPham();
        ArrayList<String> tenSP = new ArrayList<>();
        for (SanPhamDTO s : dsSP) tenSP.add(s.getTenSP());
        ArrayAdapter<String> adapterSP = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenSP);
        binding.spSanPham.setAdapter(adapterSP);
    }
}