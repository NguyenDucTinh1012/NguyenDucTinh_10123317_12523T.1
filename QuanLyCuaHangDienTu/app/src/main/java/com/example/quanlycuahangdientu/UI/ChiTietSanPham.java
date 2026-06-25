package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.LoaiSanPhamBUS;
import com.example.quanlycuahangdientu.BUS.SanPhamBUS;
import com.example.quanlycuahangdientu.BUS.ThuongHieuBUS;
import com.example.quanlycuahangdientu.DTO.LoaiSanPhamDTO;
import com.example.quanlycuahangdientu.DTO.SanPhamDTO;
import com.example.quanlycuahangdientu.DTO.ThuongHieuDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityChiTietSanPhamBinding;

import java.util.ArrayList;

public class ChiTietSanPham extends AppCompatActivity {
    private ActivityChiTietSanPhamBinding binding;
    private SanPhamBUS spbus;
    private LoaiSanPhamBUS loaiBUS;
    private ThuongHieuBUS thBUS;
    private String tenAnh = "";
    private ArrayList<LoaiSanPhamDTO> listLoai;
    private ArrayList<ThuongHieuDTO> listTH;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityChiTietSanPhamBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Khởi tạo BUS
        spbus = new SanPhamBUS(this);
        loaiBUS = new LoaiSanPhamBUS(this);
        thBUS = new ThuongHieuBUS(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LoadSpinner(); // Phải load spinner trước khi nhận dữ liệu để chọn đúng vị trí
        NhanDuLieu();
        ChonAnh();
        SuKien();
    }

    private void SuKien() {
        Them();
        Sua();
        Xoa();
        LamMoi();
    }

    private void LamMoi() {
        binding.btnLamMoi.setOnClickListener(v -> {
            binding.edtMaSP.setText("");
            binding.edtTenSP.setText("");
            binding.edtGiaBan.setText("");
            binding.edtSoLuong.setText("");
            binding.edtBaoHanh.setText("");
            binding.edtMoTa.setText("");
            binding.imgSanPham.setImageResource(R.drawable.icon_sanpham_default);
            binding.spLoaiSP.setSelection(0);
            binding.spThuongHieu.setSelection(0);
            tenAnh = "";
            binding.edtMaSP.setEnabled(true);
        });
    }

    private void Xoa() {
        binding.btnXoa.setOnClickListener(v -> {
            String maSP = binding.edtMaSP.getText().toString().trim();
            if (maSP.isEmpty()) {
                thongBao("Lỗi", "Vui lòng nhập mã sản phẩm");
                return;
            }
            AlertDialog.Builder al = new AlertDialog.Builder(this);
            al.setTitle("Xóa sản phẩm");
            al.setMessage("Bạn có chắc chắn muốn xóa sản phẩm này?");
            al.setPositiveButton("Có", (dialog, which) -> {
                spbus.XoaSanPham(maSP);
                thongBao("Thông báo", "Xóa sản phẩm thành công");
                binding.edtMaSP.setText("");
                binding.edtTenSP.setText("");
                binding.edtGiaBan.setText("");
                binding.edtSoLuong.setText("");
                binding.edtBaoHanh.setText("");
                binding.edtMoTa.setText("");
                binding.imgSanPham.setImageResource(R.drawable.icon_sanpham_default);
                binding.spLoaiSP.setSelection(0);
                binding.spThuongHieu.setSelection(0);
                tenAnh = "";
            });
            al.setNegativeButton("Không", null);
            al.show();
        });
    }

    private void Sua() {
        binding.btnSua.setOnClickListener(v -> {
            String maSP = binding.edtMaSP.getText().toString().trim();
            String tenSP = binding.edtTenSP.getText().toString().trim();
            String giaBanStr = binding.edtGiaBan.getText().toString().trim();
            String soLuongStr = binding.edtSoLuong.getText().toString().trim();
            String baoHanh = binding.edtBaoHanh.getText().toString().trim();
            String moTa = binding.edtMoTa.getText().toString().trim();
            String maLoai = listLoai.get(binding.spLoaiSP.getSelectedItemPosition()).getMaLoai();
            String maTH = listTH.get(binding.spThuongHieu.getSelectedItemPosition()).getMaThuongHieu();
            if (maSP.isEmpty() || tenSP.isEmpty() || giaBanStr.isEmpty()
                    || soLuongStr.isEmpty() || baoHanh.isEmpty() || moTa.isEmpty()) {
                thongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }

// làm sạch số
            giaBanStr = giaBanStr.replaceAll("[^0-9]", "");
            soLuongStr = soLuongStr.replaceAll("[^0-9]", "");

// check sau khi làm sạch
            if (giaBanStr.isEmpty()) {
                thongBao("Lỗi", "Giá bán phải là số");
                return;
            }

            if (soLuongStr.isEmpty()) {
                thongBao("Lỗi", "Số lượng phải là số");
                return;
            }
            double giaBan = Double.parseDouble(giaBanStr);
            int soLuong = Integer.parseInt(soLuongStr);
            SanPhamDTO sp = new SanPhamDTO(maSP, tenSP, giaBan, soLuong, baoHanh, moTa, tenAnh, maLoai, maTH);
            spbus.SuaSanPham(sp);
            thongBao("Thông báo", "Sửa sản phẩm thành công");
        });
    }

    private void Them() {
        binding.btnThem.setOnClickListener(v -> {
            binding.edtMaSP.setEnabled(true); // Cho phép nhập lại mã
            String maSP = binding.edtMaSP.getText().toString().trim();
            String tenSP = binding.edtTenSP.getText().toString().trim();
            String giaBanStr = binding.edtGiaBan.getText().toString().trim();
            String soLuongStr = binding.edtSoLuong.getText().toString().trim();
            String baoHanh = binding.edtBaoHanh.getText().toString().trim();
            String moTa = binding.edtMoTa.getText().toString().trim();

            String maLoai = listLoai.get(binding.spLoaiSP.getSelectedItemPosition()).getMaLoai();
            String maTH = listTH.get(binding.spThuongHieu.getSelectedItemPosition()).getMaThuongHieu();

            // Check rỗng
            if (maSP.isEmpty() || tenSP.isEmpty() || giaBanStr.isEmpty()
                    || soLuongStr.isEmpty() || baoHanh.isEmpty() || moTa.isEmpty()) {
                thongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }

            // Check số
            if (!giaBanStr.matches("\\d+")) {
                thongBao("Lỗi", "Giá bán phải là số");
                return;
            }

            if (!soLuongStr.matches("\\d+")) {
                thongBao("Lỗi", "Số lượng phải là số nguyên dương");
                return;
            }

            double giaBan = Double.parseDouble(giaBanStr);
            int soLuong = Integer.parseInt(soLuongStr);


            SanPhamDTO sp = new SanPhamDTO(maSP, tenSP, giaBan, soLuong, baoHanh, moTa, tenAnh, maLoai, maTH);
                if(spbus.kiemTraTrungMa(maSP)){
                    thongBao("Lỗi", "Mã sản phẩm đã tồn tại");
                    return;
                }
            spbus.ThemSanPham(sp);
            thongBao("Thông báo", "Thêm sản phẩm thành công");
        });
    }
    private void thongBao(String tieuDe, String noiDung) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(tieuDe)
                .setMessage(noiDung)
                .setPositiveButton("OK", null)
                .show();
    }

    private void ChonAnh() {
        binding.btnChonAnh.setOnClickListener(v -> {
            String[] dsAnh = {"anh_laptop_dell","anh_laptop_hp","anh_laptop","icon_sanpham_default"};

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Chọn ảnh sản phẩm")
                    .setItems(dsAnh, (dialog, which) -> {
                        tenAnh = dsAnh[which];
                        int resId = getResources().getIdentifier(tenAnh, "drawable", getPackageName());
                        if (resId != 0) {
                            binding.imgSanPham.setImageResource(resId);
                        }
                    })
                    .show();
        });
    }
    private void LoadSpinner() {
        // 1. Load Loại sản phẩm
        listLoai = loaiBUS.getAllLoaiSP();
        ArrayList<String> tenLoai = new ArrayList<>();
        for (LoaiSanPhamDTO l : listLoai) tenLoai.add(l.getTenLoai());
        ArrayAdapter<String> adapterLoai = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenLoai);
        binding.spLoaiSP.setAdapter(adapterLoai);

        // 2. Load Thương hiệu
        listTH = thBUS.getAllThuongHieu();
        ArrayList<String> tenTH = new ArrayList<>();
        for (ThuongHieuDTO t : listTH) tenTH.add(t.getTenThuongHieu());
        ArrayAdapter<String> adapterTH = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenTH);
        binding.spThuongHieu.setAdapter(adapterTH);
    }

    private void NhanDuLieu() {
        String maSP = getIntent().getStringExtra("MASP");
        if (maSP != null) {
            // CHẾ ĐỘ SỬA/CHI TIẾT
            SanPhamDTO sp = spbus.LaySanPhamTheoMa(maSP);
            if (sp != null) {
                binding.edtMaSP.setText(sp.getMaSP());
                binding.edtMaSP.setEnabled(false); // Không cho sửa mã
                binding.edtTenSP.setText(sp.getTenSP());
                binding.edtGiaBan.setText(String.valueOf(sp.getGiaBan()));
                binding.edtSoLuong.setText(String.valueOf(sp.getSoLuong()));
                binding.edtBaoHanh.setText(String.valueOf(sp.getBaoHanh()));
                binding.edtMoTa.setText(sp.getMoTa());

                // Hiển thị ảnh
                if (sp.getHinhAnh() != null) {
                    int resId = getResources().getIdentifier(sp.getHinhAnh(), "drawable", getPackageName());
                    if (resId != 0) binding.imgSanPham.setImageResource(resId);
                    else binding.imgSanPham.setImageResource(R.drawable.icon_sanpham_default);
                }

                // Chọn đúng Loại SP trên Spinner
                for (int i = 0; i < listLoai.size(); i++) {
                    if (listLoai.get(i).getMaLoai().equals(sp.getMaLoai())) {
                        binding.spLoaiSP.setSelection(i);
                        break;
                    }
                }

                // Chọn đúng Thương hiệu trên Spinner
                for (int i = 0; i < listTH.size(); i++) {
                    if (listTH.get(i).getMaThuongHieu().equals(sp.getMaThuongHieu())) {
                        binding.spThuongHieu.setSelection(i);
                        break;
                    }
                }

            }
        }

    }
}