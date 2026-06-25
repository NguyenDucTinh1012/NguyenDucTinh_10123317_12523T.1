package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.view.View; // Thêm import này
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.KhachHangBUS;
import com.example.quanlycuahangdientu.DTO.KhachHangDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityChiTietKhachHangBinding;

public class ChiTietKhachHang extends AppCompatActivity {
    private ActivityChiTietKhachHangBinding binding;
    private KhachHangBUS khbus; // Nên để private

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityChiTietKhachHangBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Khởi tạo BUS dùng chung
        khbus = new KhachHangBUS(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        NhanDuLieu();
        SuKien();
    }

    private void SuKien() {
        sua(); // Đây là nút Lưu (bao gồm cả Thêm và Sửa)
        xoa();
    }

    private void xoa() {
        binding.btnXoa.setOnClickListener(v -> {
            String maKH = binding.edtMaKH.getText().toString().trim();
            if (maKH.isEmpty()) {
                thongBao("Lỗi", "Không tìm thấy mã khách hàng để xóa", false);
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận")
                    .setMessage("Bạn có chắc chắn muốn xóa khách hàng này?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        khbus.XoaKhachHang(maKH);
                        thongBao("Thông báo", "Xóa thành công", true);
                    })
                    .setNegativeButton("Không", null)
                    .show();
        });
    }

    private void sua() {
        binding.btnSua.setOnClickListener(v -> {
            String maKH = binding.edtMaKH.getText().toString().trim();
            String hoTen = binding.edtHoTen.getText().toString().trim();
            String sdt = binding.edtSDT.getText().toString().trim();
            String diaChi = binding.edtDiaChi.getText().toString().trim();
            String email = binding.edtEmail.getText().toString().trim();
            String ghiChu = binding.edtGhiChu.getText().toString().trim();

            // 1. Kiểm tra trống
            if (maKH.isEmpty() || hoTen.isEmpty() || sdt.isEmpty() || diaChi.isEmpty() || email.isEmpty()) {
                thongBao("Thông báo", "Vui lòng nhập đầy đủ thông tin", false);
                return;
            }

            // 2. Kiểm tra định dạng
            if (!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
                thongBao("Thông báo", "Email không hợp lệ", false);
                return;
            }
            if (sdt.length() != 10 || !sdt.startsWith("0")) {
                thongBao("Thông báo", "Số điện thoại không hợp lệ (10 số, bắt đầu bằng 0)", false);
                return;
            }

            KhachHangDTO kh = new KhachHangDTO(maKH, hoTen, sdt, diaChi, email, ghiChu);


            if (getIntent().getStringExtra("MAKH") != null) {
                // ĐANG SỬA
                khbus.SuaKhachHang(kh);
                thongBao("Thông báo", "Cập nhật thành công", true);
            }
        });
    }

    // Hàm thông báo linh hoạt: isFinish = true sẽ đóng màn hình sau khi bấm OK
    private void thongBao(String tieuDe, String noiDung, boolean isFinish) {
        AlertDialog.Builder al = new AlertDialog.Builder(this);
        al.setTitle(tieuDe);
        al.setMessage(noiDung);
        al.setCancelable(false);
        al.setPositiveButton("OK", (dialog, which) -> {
            if (isFinish) finish();
        });
        al.show();
    }

    private void NhanDuLieu() {
        String maKH = getIntent().getStringExtra("MAKH");
        if (maKH != null) {
            // Chế độ SỬA
            KhachHangDTO kh = khbus.LayKhachHangTheoMa(maKH);
            if (kh != null) {
                binding.edtMaKH.setText(kh.getMaKH());
                binding.edtMaKH.setEnabled(false); // Không cho sửa mã khi đang edit
                binding.edtHoTen.setText(kh.getHoTen());
                binding.edtSDT.setText(kh.getSoDienThoai());
                binding.edtDiaChi.setText(kh.getDiaChi());
                binding.edtEmail.setText(kh.getEmail());
                binding.edtGhiChu.setText(kh.getGhiChu());
            }
        }
    }
}