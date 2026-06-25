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
import com.example.quanlycuahangdientu.Adapter.HoaDonNhapAdapter;
import com.example.quanlycuahangdientu.BUS.HoaDonNhapBUS;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityHoaDonNhapBinding;
import com.example.quanlycuahangdientu.databinding.ActivityMainBinding;
import com.example.quanlycuahangdientu.Adapter.HoaDonNhapAdapter;
import java.util.ArrayList;

public class HoaDonNhap extends AppCompatActivity {
    private ActivityHoaDonNhapBinding binding;
HoaDonNhapBUS hdnBUS;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityHoaDonNhapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);
        hdnBUS = new HoaDonNhapBUS(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MoToolbar();
        TimKiem();
        ThemHDN();
    }

    private void TimKiem() {
        binding.searchViewHDN.setOnQueryTextListener(new android.widget.SearchView.OnQueryTextListener() {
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
        ArrayList<HoaDonNhapDTO> ds = hdnBUS.timKiemHoaDon(keyword);
        HoaDonNhapAdapter adapter = new HoaDonNhapAdapter(this, ds);
        binding.rcvHoaDonNhap.setLayoutManager(new LinearLayoutManager(this));
        binding.rcvHoaDonNhap.setAdapter(adapter);
    }

    private void ThemHDN() {
        binding.btnThemHDN.setOnClickListener(v -> {
            Intent intent = new Intent(this, Them_HDN.class);
            startActivity(intent);
        });
    }
    // Trong file HoaDonNhap.java (Màn hình hiển thị toàn bộ hóa đơn)
    @Override
    protected void onResume() {
        super.onResume();
        // Gọi hàm load dữ liệu của bạn ở đây
        loadDanhSachHoaDon();
    }

    private void loadDanhSachHoaDon() {
        ArrayList<HoaDonNhapDTO> ds = hdnBUS.getAllHoaDonNhap();
        HoaDonNhapAdapter adapter = new HoaDonNhapAdapter(this, ds);
        binding.rcvHoaDonNhap.setLayoutManager(new LinearLayoutManager(this));
        binding.rcvHoaDonNhap.setAdapter(adapter);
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