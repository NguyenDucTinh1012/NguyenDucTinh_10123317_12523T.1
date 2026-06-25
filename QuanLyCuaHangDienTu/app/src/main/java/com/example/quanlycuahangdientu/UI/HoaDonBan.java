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

import com.example.quanlycuahangdientu.Adapter.HoaDonBanAdapter;
import com.example.quanlycuahangdientu.Adapter.HoaDonNhapAdapter;
import com.example.quanlycuahangdientu.BUS.HoaDonBanBUS;
import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityHoaDonBanBinding;

import java.util.ArrayList;

public class HoaDonBan extends AppCompatActivity {
    private ActivityHoaDonBanBinding binding;
    private HoaDonBanBUS hoaDonBanBUS;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityHoaDonBanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        hoaDonBanBUS = new HoaDonBanBUS(this);
        MoToolbar();
        ThemKhachHang();
        TimKiem();
    }

    private void TimKiem() {
        binding.searchViewHDB.setOnQueryTextListener(new android.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                hienThiTimKiem(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                hienThiTimKiem(newText);
                return false;
            }
        });
    }

    private void hienThiTimKiem(String keyword) {
        ArrayList<HoaDonBanDTO> ds =  hoaDonBanBUS.timKiem(keyword);
       HoaDonBanAdapter adapter = new HoaDonBanAdapter(this, ds);
        binding.rcvHoaDonBan.setLayoutManager(new LinearLayoutManager(this));
        binding.rcvHoaDonBan.setAdapter(adapter);
    }


    private void ThemKhachHang() {
        binding.btnThemHDB.setOnClickListener(v -> {
            startActivity(new Intent(this, ThemHDB.class));
        });
    }

    private void loadDanhSachHoaDon() {
        // 1. Gọi BUS lấy dữ liệu
        ArrayList<HoaDonBanDTO> ds = hoaDonBanBUS.getAllHoaDonBan();

        // 2. Khởi tạo Adapter (Bạn cần tạo HoaDonBanAdapter tương tự HoaDonNhapAdapter)
        HoaDonBanAdapter adapter = new HoaDonBanAdapter(this, ds);

        // 3. Đưa vào RecyclerView
        binding.rcvHoaDonBan.setLayoutManager(new LinearLayoutManager(this));
        binding.rcvHoaDonBan.setAdapter(adapter);
    }

    // Gọi hàm này trong onResume() để luôn cập nhật dữ liệu mới nhất
    @Override
    protected void onResume() {
        super.onResume();
        loadDanhSachHoaDon();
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