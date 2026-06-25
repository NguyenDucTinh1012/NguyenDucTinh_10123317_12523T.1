package com.example.quanlycuahangdientu.UI;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.PopupMenu;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager; // Thêm cái này

import com.example.quanlycuahangdientu.Adapter.SanPhamAdapter;
import com.example.quanlycuahangdientu.BUS.LoaiSanPhamBUS;
import com.example.quanlycuahangdientu.BUS.SanPhamBUS;
import com.example.quanlycuahangdientu.BUS.ThuongHieuBUS;
import com.example.quanlycuahangdientu.DTO.LoaiSanPhamDTO;
import com.example.quanlycuahangdientu.DTO.ThuongHieuDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivitySanPhamBinding;

import java.util.ArrayList;

public class SanPham extends AppCompatActivity {

    private ActivitySanPhamBinding binding;
    private SanPhamAdapter adapter;
    private SanPhamBUS spbus;
    private LoaiSanPhamBUS loaiSPBUS;
    private ThuongHieuBUS thuongHieuBUS;

    private ArrayList<LoaiSanPhamDTO> listLoai;
    private ArrayList<ThuongHieuDTO> listThuongHieu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySanPhamBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 1. Khởi tạo BUS
        spbus = new SanPhamBUS(this);
        loaiSPBUS = new LoaiSanPhamBUS(this);
        thuongHieuBUS = new ThuongHieuBUS(this);

        // 2. Cấu hình RecyclerView (QUAN TRỌNG: Thiếu cái này sẽ không hiện gì)
        binding.rvSanPham.setLayoutManager(new LinearLayoutManager(this));

        // 3. Toolbar
        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MoToolbar();
        LoadSpinner();
        LoadDuLieu();
        SuKien();
    }

    // Tự động làm mới dữ liệu khi quay lại từ màn hình Chi tiết
    @Override
    protected void onResume() {
        super.onResume();
        LoadDuLieu();
    }

    private void SuKien() {
        // Nút thêm sản phẩm
        binding.fabThem.setOnClickListener(v -> {
            Intent intent = new Intent(this, ChiTietSanPham.class);
            startActivity(intent);
        });

        TimKiem();
    }

    private void TimKiem() {
        binding.searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                thucHienLoc(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                thucHienLoc(newText);
                return true;
            }

            private void thucHienLoc(String text) {
                adapter = new SanPhamAdapter(SanPham.this, spbus.timKiemSanPham(text));
                binding.rvSanPham.setAdapter(adapter);
                truyenDuLieu();
            }
        });
    }

    private void LoadDuLieu() {
        // Đổ toàn bộ danh sách sản phẩm lên View
        adapter = new SanPhamAdapter(this, spbus.getAllSanPham());
        binding.rvSanPham.setAdapter(adapter);
        truyenDuLieu();
    }

    private void truyenDuLieu() {
        if (adapter != null) {
            adapter.setOnItemClickListener(sp -> {
                Intent intent = new Intent(this, ChiTietSanPham.class);
                intent.putExtra("MASP", sp.getMaSP());
                startActivity(intent);
            });
        }
    }

    private void LoadSpinner() {
        // --- Đổ dữ liệu Loại SP ---
        listLoai = loaiSPBUS.getAllLoaiSP();
        ArrayList<String> tenLoai = new ArrayList<>();
        tenLoai.add("--- Tất cả loại ---");
        for (LoaiSanPhamDTO l : listLoai) tenLoai.add(l.getTenLoai());

        binding.spLoaiSP.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenLoai));
        binding.spLoaiSP.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                if (pos == 0) LoadDuLieu();
                else {
                    String ma = listLoai.get(pos - 1).getMaLoai();
                    adapter = new SanPhamAdapter(SanPham.this, spbus.timTheoLoai(ma));
                    binding.rvSanPham.setAdapter(adapter);
                    truyenDuLieu();
                }
            }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });

        // --- Đổ dữ liệu Thương hiệu ---
        listThuongHieu = thuongHieuBUS.getAllThuongHieu();
        ArrayList<String> tenTH = new ArrayList<>();
        tenTH.add("--- Tất cả thương hiệu ---");
        for (ThuongHieuDTO th : listThuongHieu) tenTH.add(th.getTenThuongHieu());

        binding.spThuongHieu.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenTH));
        binding.spThuongHieu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                if (pos == 0) LoadDuLieu();
                else {
                    String ma = listThuongHieu.get(pos - 1).getMaThuongHieu();
                    adapter = new SanPhamAdapter(SanPham.this, spbus.timTheoThuongHieu(ma));
                    binding.rvSanPham.setAdapter(adapter);
                    truyenDuLieu();
                }
            }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });
    }

    // ================= TOOLBAR MENU =================
    private void MoToolbar() {
        binding.toolbar.setNavigationOnClickListener(v -> {
            View view = getLayoutInflater().inflate(R.layout.nav_header, null);

            DisplayMetrics dm = getResources().getDisplayMetrics();
            int width = (int) (dm.widthPixels * 0.8);

            PopupWindow popupWindow = new PopupWindow(view, width,
                    dm.heightPixels, true);

            popupWindow.showAtLocation(
                    findViewById(android.R.id.content),
                    android.view.Gravity.START,
                    0,
                    0
            );
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_account) {
            PopupMenu popupMenu = new PopupMenu(this, binding.toolbar);
            popupMenu.getMenuInflater().inflate(R.menu.account_menu, popupMenu.getMenu());
            popupMenu.show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}