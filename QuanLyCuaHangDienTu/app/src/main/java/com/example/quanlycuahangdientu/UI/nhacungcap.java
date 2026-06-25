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

import com.example.quanlycuahangdientu.Adapter.NhaCungCapAdapter;
import com.example.quanlycuahangdientu.BUS.NhaCungCapBUS;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityNhacungcapBinding;

public class nhacungcap extends AppCompatActivity {
    private ActivityNhacungcapBinding binding;
    private NhaCungCapAdapter adapter;
    private NhaCungCapBUS nccbus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityNhacungcapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        nccbus = new NhaCungCapBUS(this);
        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);
        nccbus = new NhaCungCapBUS(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Cài đặt LayoutManager 1 lần duy nhất
        binding.rvNhaCungCap.setLayoutManager(new LinearLayoutManager(this));

        MoToolbar();
        SuKien();
    }

    // Hàm này tự động chạy khi quay lại từ màn hình Chi tiết (sau khi Thêm/Sửa/Xóa)
    @Override
    protected void onResume() {
        super.onResume();
        LoadDuLieu();
        truyenDuLieu();
    }

    private void SuKien() {
        ThemMoi();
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
                adapter = new NhaCungCapAdapter(nhacungcap.this, nccbus.timKiemNhaCungCap(text));
                binding.rvNhaCungCap.setAdapter(adapter);
                truyenDuLieu(); // Gán lại sự kiện click cho danh sách đã lọc
            }
        });
    }

    private void ThemMoi() {
        binding.fabThem.setOnClickListener(v -> {
            Intent intent = new Intent(this, chiTietNhaCungCap.class);
            startActivity(intent);
        });
    }

    private void LoadDuLieu() {
        // Luôn lấy dữ liệu mới nhất từ BUS
        adapter = new NhaCungCapAdapter(this, nccbus.LayDanhSachNhaCungCap());
        binding.rvNhaCungCap.setAdapter(adapter);
    }

    private void truyenDuLieu() {
        if (adapter != null) {
            adapter.setOnItemClickListener(ncc -> {
                Intent intent = new Intent(this, chiTietNhaCungCap.class);
                intent.putExtra("MANCC", ncc.getMaNCC());
                startActivity(intent);
            });
        }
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