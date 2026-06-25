package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.DAL.NhanVienDAL;
import com.example.quanlycuahangdientu.DAL.taiKhoanDAL;
import com.example.quanlycuahangdientu.DTO.NhanVienDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityThemNhanVienBinding;

import java.util.ArrayList;

public class ThemNhanVien extends AppCompatActivity {
    private String tenAnh = "";
    NhanVienDAL nhanVienDAL ;
    private taiKhoanDAL TaiKhoanDAL;
    private ActivityThemNhanVienBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityThemNhanVienBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nhanVienDAL = new NhanVienDAL(this);
        TaiKhoanDAL = new taiKhoanDAL(this);

        DoTaiKhoanLenSpinner();
        ChonAnh();
        ThemNhanVien();
    }

    private void DoTaiKhoanLenSpinner() {
        ArrayList<String> dsTaiKhoan =
                TaiKhoanDAL.getDanhSachTaiKhoan();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        dsTaiKhoan);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.spTaiKhoan.setAdapter(adapter);
    }


    private void ChonAnh() {
        binding.btnChonAnh.setOnClickListener(v -> {
            String[] dsAnh = {"ic_account", "ic_nhanvien", "ic_account_circle"};

            new androidx.appcompat.app.AlertDialog.Builder(this).setTitle("Chọn ảnh").setItems(dsAnh, (dialog, which) -> {

                tenAnh = dsAnh[which];

                thongBao("Ảnh đã chọn", tenAnh);

                int resId = getResources().getIdentifier(
                        tenAnh,
                        "drawable",
                        getPackageName());

                binding.imgAnh.setImageResource(resId);

            }).show();
        });
    }

    private void thongBao(String tieuDe, String noiDung) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(tieuDe)
                .setMessage(noiDung)
                .setPositiveButton("OK", null)
                .show();
    }
    private void ThemNhanVien() {

        binding.btnThem.setOnClickListener(v -> {

            String maNV = binding.edtMaNV.getText().toString().trim();
            String hoTen = binding.edtHoTen.getText().toString().trim();
            String sdt = binding.edtSDT.getText().toString().trim();
            String queQuan = binding.edtQueQuan.getText().toString().trim();
            String email = binding.edtEmail.getText().toString().trim();

            if (maNV.isEmpty()
                    || hoTen.isEmpty()
                    || sdt.isEmpty()
                    || queQuan.isEmpty()
                    || email.isEmpty()) {

                thongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }

            if (nhanVienDAL.kiemTratrungMa(maNV)) {

                thongBao("Lỗi", "Mã nhân viên đã tồn tại");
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

            if (tenAnh.isEmpty()) {

                thongBao("Lỗi", "Vui lòng chọn ảnh");
                return;
            }

            try {

                NhanVienDTO nv = new NhanVienDTO();

                nv.setMaNV(maNV);
                nv.setHoTen(hoTen);
                nv.setSoDienThoai(sdt);
                nv.setQueQuan(queQuan);
                nv.setEmail(email);
                nv.setAnh(tenAnh);

                nv.setTenDangNhap(
                        binding.spTaiKhoan
                                .getSelectedItem()
                                .toString());

                nhanVienDAL.ThemNhanVien(nv);

                new androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("Thông báo")
                        .setMessage("Thêm nhân viên thành công")
                        .setPositiveButton("OK",
                                (dialog, which) -> finish())
                        .show();

            } catch (Exception e) {

                thongBao("Lỗi",
                        "Thêm nhân viên thất bại\n" + e.getMessage());

                e.printStackTrace();
            }
        });
    }

}