package com.example.quanlycuahangdientu.UI;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.PopupMenu;
import android.widget.PopupWindow;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.TaiKhoanBUS;
import com.example.quanlycuahangdientu.DTO.TaiKhoanDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityTaiKhoanBinding;

import java.util.ArrayList;

// ... các import giữ nguyên

public class TaiKhoan extends AppCompatActivity {
    private ActivityTaiKhoanBinding binding;
    // Toolbar toolbar; // Có thể bỏ vì đã có binding.toolbar
    TaiKhoanBUS tkbus;
    ArrayList<String> arr;
    ArrayList<String> dsTaiKhoan;
    int viTriChon = -1;
    private View selectedView = null;
    private String tenDangNhapGoc = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityTaiKhoanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Sử dụng toolbar từ binding
        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MoToolbar();
        setUpVaiTro();
        LoadTaiKhoan();
        XuLyClickListView();
        themTaiKhoan();
        suaTaiKhoan();
        xoaTaiKhoan();
        TimKiem();
        TimKiemTheoVaiTro();
    }

    private void TimKiemTheoVaiTro() {

    }

    private void TimKiem() {

        binding.btnTim.setOnClickListener(v -> {

            String tenDangNhap =
                    binding.edtTimKiem.getText().toString().trim();

            if (tenDangNhap.isEmpty()) {

                hienThiThongBao(
                        "Thông báo",
                        "Vui lòng nhập tên đăng nhập cần tìm!"
                );

                return;
            }

            dsTaiKhoan = tkbus.timKiem(tenDangNhap);

            ArrayAdapter<String> adapter =
                    new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_list_item_1,
                            dsTaiKhoan
                    );

            binding.lvTaiKhoan.setAdapter(adapter);

            if(dsTaiKhoan.size() == 0){
                hienThiThongBao(
                        "Thông báo",
                        "Không tìm thấy tài khoản!"
                );
            }
        });
    }

    private void xoaTaiKhoan() {

        binding.btnXoa.setOnClickListener(v -> {

            String tenDangNhap =
                    binding.edtTenDangNhap.getText().toString().trim();

            if (tenDangNhap.isEmpty()) {

                hienThiThongBao(
                        "Thông báo",
                        "Vui lòng chọn tài khoản cần xóa!"
                );

                return;
            }

            new AlertDialog.Builder(TaiKhoan.this)
                    .setTitle("Xác nhận")
                    .setMessage(
                            "Bạn có chắc muốn xóa tài khoản " +
                                    tenDangNhap +
                                    " không?"
                    )
                    .setPositiveButton("Có", (dialog, which) -> {

                        tkbus.xoaTaiKhoan(tenDangNhap);

                        hienThiThongBao(
                                "Thành công",
                                "Xóa tài khoản thành công!"
                        );

                        LoadTaiKhoan();
                        resetForm();
                    })
                    .setNegativeButton("Không", null)
                    .show();
        });
    }

    private void suaTaiKhoan() {

        binding.btnSua.setOnClickListener(v -> {

            if (!kiemTraDuLieu())
                return;

            String tenDangNhap =
                    binding.edtTenDangNhap.getText().toString().trim();

            String matKhau =
                    binding.edtMatKhau.getText().toString().trim();

            String vaiTro =
                    binding.spVaiTro.getSelectedItem().toString();

            if (!tenDangNhap.equals(tenDangNhapGoc)) {

                hienThiThongBao(
                        "Thông báo",
                        "Tên đăng nhập là khóa chính, không được chỉnh sửa!"
                );

                return;
            }

            TaiKhoanDTO tk =
                    new TaiKhoanDTO(
                            tenDangNhap,
                            matKhau,
                            vaiTro
                    );

            tkbus.suaTaiKhoan(tk);

            hienThiThongBao(
                    "Thành công",
                    "Cập nhật tài khoản thành công!"
            );

            LoadTaiKhoan();
            resetForm();
        });
    }

    private void themTaiKhoan() {

        binding.btnThem.setOnClickListener(v -> {

            if (!kiemTraDuLieu())
                return;

            String tenDangNhap =
                    binding.edtTenDangNhap.getText().toString().trim();

            String matKhau =
                    binding.edtMatKhau.getText().toString().trim();

            String vaiTro =
                    binding.spVaiTro.getSelectedItem().toString();

            if (tkbus.KiemTraTrungMa(tenDangNhap)) {

                hienThiThongBao(
                        "Thông báo",
                        "Tên đăng nhập đã tồn tại!"
                );

                return;
            }

            TaiKhoanDTO tk =
                    new TaiKhoanDTO(
                            tenDangNhap,
                            matKhau,
                            vaiTro
                    );

            tkbus.themTaiKhoan(tk);

            hienThiThongBao(
                    "Thành công",
                    "Thêm tài khoản thành công!"
            );

            LoadTaiKhoan();
            resetForm();
        });
    }

    private void LoadTaiKhoan() {

        tkbus = new TaiKhoanBUS(this);

        dsTaiKhoan = tkbus.layTatCaTaiKhoan();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        dsTaiKhoan);

        binding.lvTaiKhoan.setAdapter(adapter);
    }

    private void XuLyClickListView() {

        binding.lvTaiKhoan.setOnItemClickListener((parent, view, position, id) -> {

            if (selectedView != null) {
                selectedView.setBackgroundColor(
                        getResources().getColor(android.R.color.transparent)
                );
            }

            view.setBackgroundColor(
                    getResources().getColor(android.R.color.holo_blue_light)
            );

            selectedView = view;

            String dong = dsTaiKhoan.get(position);

            String[] tach = dong.split("\\s+");

            binding.edtTenDangNhap.setText(tach[0]);
            binding.edtMatKhau.setText(tach[1]);

            if (tach[2].equals("Admin")) {
                binding.spVaiTro.setSelection(1);
            } else {
                binding.spVaiTro.setSelection(2);
            }

            tenDangNhapGoc = tach[0];
        });
    }

    private void setUpVaiTro() {
        // QUAN TRỌNG: Khởi tạo danh sách tại đây
        arr = new ArrayList<>();
        arr.add("Chọn vai trò");
        arr.add("Admin");
        arr.add("Nhân Viên");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                arr);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        binding.spVaiTro.setAdapter(adapter);
    }

    private void MoToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> {
            View view = getLayoutInflater().inflate(R.layout.nav_header, null);
            DisplayMetrics dm = getResources().getDisplayMetrics();
            int width = (int) (dm.widthPixels * 0.8);
            int height = dm.heightPixels;

            PopupWindow popupWindow = new PopupWindow(view, width, height, true);
            popupWindow.showAtLocation(
                    findViewById(android.R.id.content),
                    android.view.Gravity.START,
                    0,
                    0
            );
        });
    }
    private void hienThiThongBao(String tieuDe, String noiDung) {
        new AlertDialog.Builder(TaiKhoan.this)
                .setTitle(tieuDe)
                .setMessage(noiDung)
                .setPositiveButton("OK", null)
                .show();
    }
    private void resetForm() {

        binding.edtTenDangNhap.setText("");
        binding.edtMatKhau.setText("");
        binding.spVaiTro.setSelection(0);

        tenDangNhapGoc = "";

        if (selectedView != null) {
            selectedView.setBackgroundColor(
                    getResources().getColor(android.R.color.transparent)
            );
            selectedView = null;
        }
    }
    private boolean kiemTraDuLieu() {

        String tenDangNhap =
                binding.edtTenDangNhap.getText().toString().trim();

        String matKhau =
                binding.edtMatKhau.getText().toString().trim();

        String vaiTro =
                binding.spVaiTro.getSelectedItem().toString();

        if (tenDangNhap.isEmpty()) {
            binding.edtTenDangNhap.setError("Không được để trống");
            return false;
        }

        if (matKhau.isEmpty()) {
            binding.edtMatKhau.setError("Không được để trống");
            return false;
        }

        if (vaiTro.equals("Chọn vai trò")) {

            hienThiThongBao(
                    "Thông báo",
                    "Vui lòng chọn vai trò!"
            );

            return false;
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_account) {
            // Sử dụng binding.toolbar để neo (anchor) PopupMenu
            PopupMenu popupMenu = new PopupMenu(this, binding.toolbar);
            popupMenu.getMenuInflater().inflate(R.menu.account_menu, popupMenu.getMenu());
            popupMenu.show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }
}