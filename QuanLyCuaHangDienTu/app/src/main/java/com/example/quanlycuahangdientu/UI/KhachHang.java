package com.example.quanlycuahangdientu.UI;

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

import com.example.quanlycuahangdientu.Adapter.KhachHangAdapter;
import com.example.quanlycuahangdientu.BUS.KhachHangBUS;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityKhachHangBinding;

public class KhachHang extends AppCompatActivity {
    private ActivityKhachHangBinding binding;
    KhachHangAdapter adapter;
    KhachHangBUS khbus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityKhachHangBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        khbus = new KhachHangBUS(this);
        binding.rvNhaCungCap.setLayoutManager(new LinearLayoutManager(this));

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MoToolbar();
        TimKiem();
    }

    private void TimKiem() {
        binding.searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                thucHienTimKiem(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                thucHienTimKiem(newText);
                return true;
            }

            private void thucHienTimKiem(String text) {
                // Lấy danh sách đã lọc từ database
                adapter = new KhachHangAdapter(KhachHang.this, khbus.timKiemKhachHang(text));
                binding.rvNhaCungCap.setAdapter(adapter);
                // Gán lại sự kiện click cho danh sách mới
                truyenDuLieu();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        LoadDuLieu();
        truyenDuLieu();
    }

    private void truyenDuLieu() {
        if (adapter != null) {
            adapter.setOnItemClickListener(kh -> {
                Intent intent = new Intent(this, ChiTietKhachHang.class);
                intent.putExtra("MAKH", kh.getMaKH());
                startActivity(intent);
            });
        }
    }

    private void LoadDuLieu() {
        // Luôn lấy dữ liệu mới nhất từ BUS
        adapter = new KhachHangAdapter(this, khbus.getAllKhachHang());
        binding.rvNhaCungCap.setAdapter(adapter);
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
}