package com.example.quanlycuahangdientu.UI;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.quanlycuahangdientu.Adapter.NhanVienAdapter;
import com.example.quanlycuahangdientu.DAL.NhanVienDAL;
import com.example.quanlycuahangdientu.DTO.NhanVienDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityNhanVienBinding;
import com.example.quanlycuahangdientu.databinding.ActivityTaiKhoanBinding;

public class NhanVien extends AppCompatActivity {
    private NhanVienDAL nhanVienDAL; // Khai báo

    private NhanVienAdapter adapter;
    private ActivityNhanVienBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityNhanVienBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        nhanVienDAL = new NhanVienDAL(this);
        // Sử dụng toolbar từ binding
        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MoToolbar();
        DanhSachNhanVien();
        ThemNhanVien();
    }

    private void ThemNhanVien() {
        binding.fabThem.setOnClickListener(v -> {
            Intent intent = new Intent(this, ThemNhanVien.class);
            startActivity(intent);
        });
    }

    // Trong file NhanVien.java@Override
    protected void onResume() {
        super.onResume();
        // Gọi lại hàm load danh sách mỗi khi quay lại màn hình này
        loadDanhSach();
    }

    private void loadDanhSach() {
        // Lấy dữ liệu mới nhất từ DAL và cập nhật vào adapter
        adapter = new NhanVienAdapter(this, nhanVienDAL.getAllNhanVien());
        binding.rvNhanVien.setAdapter(adapter);
    }
    private void DanhSachNhanVien() {
        binding.rvNhanVien.setLayoutManager(new LinearLayoutManager(this));

        // Bây giờ nhanVienDAL đã khác null, có thể gọi hàm được rồi
        adapter = new NhanVienAdapter(
                this,
                nhanVienDAL.getAllNhanVien());

        binding.rvNhanVien.setAdapter(adapter);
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