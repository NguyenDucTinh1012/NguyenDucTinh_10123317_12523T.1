package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageSwitcher;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.DAL.NhanVienDAL;
import com.example.quanlycuahangdientu.DTO.NhanVienDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivitySuaNhanVienBinding;

public class SuaNhanVien extends AppCompatActivity {
    private ActivitySuaNhanVienBinding binding;
    private NhanVienDAL nhanVienDAL;
    NhanVienDTO nv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySuaNhanVienBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nhanVienDAL = new NhanVienDAL(this);

        String maNV = getIntent().getStringExtra("MANV");

         nv =
                nhanVienDAL.getNhanVienByMa(maNV);
        doDuLieu();
        XoaNhanVien();
        SuaNhanVien();
    }

    private void XoaNhanVien() {

        binding.btnXoa.setOnClickListener(v -> {

            String ma = binding.txtMaNV.getText().toString();

            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc chắn muốn xóa nhân viên này?")
                    .setPositiveButton("Có", (dialog, which) -> {

                        try {

                            nhanVienDAL.XoaNhanVien(ma);

                            new AlertDialog.Builder(this)
                                    .setTitle("Thông báo")
                                    .setMessage("Xóa nhân viên thành công")
                                    .setPositiveButton("OK",
                                            (d, w) -> finish())
                                    .show();

                        } catch (Exception e) {

                            thongBao("Lỗi",
                                    "Xóa nhân viên thất bại");
                        }

                    })
                    .setNegativeButton("Không", null)
                    .show();
        });
    }
    public void SuaNhanVien() {

        binding.btnSua.setOnClickListener(v -> {

            String hoTen = binding.txtHoTen.getText().toString().trim();
            String sdt = binding.txtSDT.getText().toString().trim();
            String queQuan = binding.txtQueQuan.getText().toString().trim();
            String email = binding.txtEmail.getText().toString().trim();

            if (hoTen.isEmpty()
                    || sdt.isEmpty()
                    || queQuan.isEmpty()
                    || email.isEmpty()) {

                thongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }

            if (!sdt.matches("\\d{10}")) {

                thongBao("Lỗi", "Số điện thoại phải gồm đúng 10 số");
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email)
                    .matches()) {

                thongBao("Lỗi", "Email không đúng định dạng");
                return;
            }

            try {

                nv.setHoTen(hoTen);
                nv.setSoDienThoai(sdt);
                nv.setQueQuan(queQuan);
                nv.setEmail(email);
                nv.setTenDangNhap(
                        binding.spTaiKhoan.getSelectedItem().toString());

                nhanVienDAL.SuaNhanVien(nv);

                new AlertDialog.Builder(this)
                        .setTitle("Thông báo")
                        .setMessage("Sửa nhân viên thành công")
                        .setPositiveButton("OK",
                                (dialog, which) -> finish())
                        .show();

            } catch (Exception e) {

                thongBao("Lỗi",
                        "Sửa nhân viên thất bại");
            }
        });
    }
    private void thongBao(String tieuDe, String noiDung) {
        new AlertDialog.Builder(this)
                .setTitle(tieuDe)
                .setMessage(noiDung)
                .setPositiveButton("OK", null)
                .show();
    }

    private void doDuLieu() {
        binding.txtMaNV.setText(nv.getMaNV());
        binding.txtHoTen.setText(nv.getHoTen());
        binding.txtSDT.setText(nv.getSoDienThoai());
        binding.txtQueQuan.setText(nv.getQueQuan());
        binding.txtEmail.setText(nv.getEmail());
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        new String[]{nv.getTenDangNhap()}
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.spTaiKhoan.setAdapter(adapter);
        int resId = getResources().getIdentifier(
                nv.getAnh(),
                "drawable",
                getPackageName());
        binding.imgAnh.setImageResource(resId);
    }

}