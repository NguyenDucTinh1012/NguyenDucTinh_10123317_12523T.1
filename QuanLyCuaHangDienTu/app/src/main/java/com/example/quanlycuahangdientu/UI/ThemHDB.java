package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.quanlycuahangdientu.Adapter.ChiTietHoaDonBanAdapter;
import com.example.quanlycuahangdientu.BUS.HoaDonBanBUS;
import com.example.quanlycuahangdientu.BUS.KhachHangBUS;
import com.example.quanlycuahangdientu.BUS.SanPhamBUS;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.KhachHangDTO;
import com.example.quanlycuahangdientu.DTO.SanPhamDTO;
import com.example.quanlycuahangdientu.databinding.ActivityThemHdbBinding;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ThemHDB extends AppCompatActivity {
    private ActivityThemHdbBinding binding;
    SanPhamBUS spBUS;
    KhachHangBUS khBUS;
    HoaDonBanBUS hdbBUS;

    ChiTietHoaDonBanAdapter adapter;

    ArrayList<SanPhamDTO> dsSanPham;
    ArrayList<KhachHangDTO> dsKhachHang;
    ArrayList<ChiTietHoaDonBanDTO> dsChiTietTam = new ArrayList<>();

    double tongTien = 0;
    String maHDBMoi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityThemHdbBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Khởi tạo BUS
        spBUS = new SanPhamBUS(this);
        khBUS = new KhachHangBUS(this);
        hdbBUS = new HoaDonBanBUS(this);

        initData();     // Khởi tạo mã HĐ và RecyclerView
        LoadSpinner();  // Load dữ liệu lên Spinner
        ThemVaoDS();    // Sự kiện nút Thêm
        LuuHoaDon();    // Sự kiện nút Lưu
        LamMoi();       // Sự kiện nút Làm mới
    }

    private void initData() {
        // Tạo mã hóa đơn tự động theo thời gian
        maHDBMoi = "HDB" + new SimpleDateFormat("ddMMyyHHmm", Locale.getDefault()).format(new Date());
        binding.tvMaHDB.setText("Mã HDB: " + maHDBMoi);
        binding.tvNgayBan.setText("Ngày bán: " + new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));
        binding.tvNhanVien.setText("Nhân viên: Admin");

        adapter = new ChiTietHoaDonBanAdapter(this, dsChiTietTam);
        binding.rvChiTietHDB.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChiTietHDB.setAdapter(adapter);

        // Xử lý xóa sản phẩm khỏi danh sách tạm
        adapter.setOnItemClickListener(position -> {
            dsChiTietTam.remove(position);
            adapter.notifyDataSetChanged();
            tinhTongTien();
            Toast.makeText(this, "Đã xóa sản phẩm", Toast.LENGTH_SHORT).show();
        });
    }

    private void LuuHoaDon() {
        binding.btnLuu.setOnClickListener(v -> {
            if (dsChiTietTam.isEmpty()) {
                Toast.makeText(this, "Vui lòng thêm sản phẩm vào hóa đơn!", Toast.LENGTH_SHORT).show();
                return;
            }

            HoaDonBanDTO hdb = new HoaDonBanDTO();
            hdb.setMaHDB(maHDBMoi);
            hdb.setNgayBan(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()));

            // Lấy mã khách hàng từ danh sách đã load
            int posKH = binding.spKhachHang.getSelectedItemPosition();
            hdb.setMaKH(dsKhachHang.get(posKH).getMaKH());

            hdb.setMaNV("NV01"); // Tạm thời để mặc định
            hdb.setTongTien(tongTien);

            if (hdbBUS.themHoaDonBanFull(hdb, dsChiTietTam)) {
                Toast.makeText(this, "Lưu hóa đơn và trừ kho thành công!", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Lỗi khi lưu hóa đơn!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void LamMoi() {
        binding.btnLamMoi.setOnClickListener(v -> {
            dsChiTietTam.clear();
            adapter.notifyDataSetChanged();
            tinhTongTien();
            binding.edtSoLuong.setText("");
            Toast.makeText(this, "Đã làm mới dữ liệu", Toast.LENGTH_SHORT).show();
        });
    }

    private void ThemVaoDS() {
        binding.btnThemSP.setOnClickListener(v -> {
            String soLuongStr = binding.edtSoLuong.getText().toString().trim();
            if (soLuongStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số lượng", Toast.LENGTH_SHORT).show();
                return;
            }

            int slMua = Integer.parseInt(soLuongStr);
            int position = binding.spSanPham.getSelectedItemPosition();
            SanPhamDTO spChon = dsSanPham.get(position);

            if (slMua > spChon.getSoLuong()) {
                Toast.makeText(this, "Kho không đủ! Còn: " + spChon.getSoLuong(), Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra trùng sản phẩm để cộng dồn
            boolean daCo = false;
            for (ChiTietHoaDonBanDTO item : dsChiTietTam) {
                if (item.getMaSP().equals(spChon.getMaSP())) {
                    item.setSoLuong(item.getSoLuong() + slMua);
                    daCo = true;
                    break;
                }
            }

            if (!daCo) {
                ChiTietHoaDonBanDTO ct = new ChiTietHoaDonBanDTO(maHDBMoi, spChon.getMaSP(), slMua, spChon.getGiaBan());
                ct.setTenSP(spChon.getTenSP());
                dsChiTietTam.add(ct);
            }

            tinhTongTien();
            adapter.notifyDataSetChanged();
            binding.edtSoLuong.setText("");
        });
    }

    private void tinhTongTien() {
        tongTien = 0;
        for (ChiTietHoaDonBanDTO ct : dsChiTietTam) {
            tongTien += ct.getSoLuong() * ct.getDonGia();
        }
        binding.tvTongTien.setText(new DecimalFormat("###,###,###").format(tongTien) + " đ");
    }

    private void LoadSpinner() {
        laodSanPham();
        loadKhachHang();
    }

    private void loadKhachHang() {
        dsKhachHang = khBUS.getAllKhachHang();
        ArrayList<String> tenKH = new ArrayList<>();
        for (KhachHangDTO s : dsKhachHang) tenKH.add(s.getHoTen());
        binding.spKhachHang.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenKH));
    }

    private void laodSanPham() {
        dsSanPham = spBUS.getAllSanPham();
        ArrayList<String> tenSP = new ArrayList<>();
        for (SanPhamDTO s : dsSanPham) {
            tenSP.add(s.getTenSP() + " (Tồn: " + s.getSoLuong() + ")");
        }
        binding.spSanPham.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenSP));
    }
}