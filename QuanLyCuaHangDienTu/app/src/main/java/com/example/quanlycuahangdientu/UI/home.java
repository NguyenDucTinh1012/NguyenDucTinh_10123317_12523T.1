package com.example.quanlycuahangdientu.UI;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityHomeBinding;

public class home extends AppCompatActivity {
    private ActivityHomeBinding binding;

    Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        toolbar  = findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(R.drawable.icon_menu);
        setSupportActionBar(toolbar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        MoToolbar();
        QuanLyTaiKhoan();
        QuanLyNhanVien();
        QuanLyDanhMuc();
        QuanLyThuongHieu();
        QuanLyNhacCungCap();
        QuanLyKhachHang();
        QuanLySanPham();
        QuanLyPhieuNhap();
        QuanLyPhieuBan();
        BaoCao();


    }
private void BaoCao() {
        binding.ThongKe.setOnClickListener( v->{
            Intent i = new Intent(home.this, BaoCao.class);
            startActivity(i);
        });
}
    private void QuanLyPhieuBan() {
        binding.layoutHoaDonBan.setOnClickListener( v->{
            Intent i = new Intent(home.this, HoaDonBan.class);
            startActivity(i);});
    }

    private void QuanLyPhieuNhap() {
        binding.layoutPhieuNhap.setOnClickListener( v->{
           Intent i = new Intent(home.this, HoaDonNhap.class);
           startActivity(i);

        });
    }

    private void QuanLySanPham() {
        binding.layoutSanPham.setOnClickListener( v->{
            Intent i = new Intent(home.this, SanPham.class);
            startActivity(i);
        });
    }

    private void QuanLyKhachHang() {
        binding.khachHang.setOnClickListener( v->{
            Intent i = new Intent(home.this, KhachHang.class);
            startActivity(i);
        });
    }

    private void QuanLyNhacCungCap() {
        binding.layoutNhaCungCap.setOnClickListener( v->{
            Intent i = new Intent(home.this, nhacungcap.class);
            startActivity(i);
        });
    }

    private void QuanLyThuongHieu() {
        binding.ThuongHieu.setOnClickListener( v->{
            Intent i = new Intent(home.this, ThuongHieu.class);
            startActivity(i);
        });
    }

    private void QuanLyDanhMuc() {
        binding.layoutDanhMuc.setOnClickListener( v->{
            Intent i = new Intent(home.this, LoaiSanPham.class);
            startActivity(i);
        });
    }

    private void MoToolbar() {
        toolbar.setNavigationOnClickListener(v -> {

            View view = getLayoutInflater()
                    .inflate(R.layout.nav_header, null);

            DisplayMetrics dm = getResources().getDisplayMetrics();

            int width = (int) (dm.widthPixels * 0.8);
            int height = dm.heightPixels;

            PopupWindow popupWindow =
                    new PopupWindow(
                            view,
                            width,
                            height,
                            true);

            popupWindow.showAtLocation(
                    findViewById(android.R.id.content),
                    android.view.Gravity.START,
                    0,
                    0
            );

        });
    }

    private void QuanLyTaiKhoan() {
        binding.taiKhoan.setOnClickListener( v->{
                Intent i = new Intent(home.this, TaiKhoan.class);
                startActivity(i);
        });
    }
    private void QuanLyNhanVien() {
        binding.layoutNhanVien.setOnClickListener( v->{
            Intent i = new Intent(home.this, NhanVien.class);
            startActivity(i);
        });
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_account) {

            PopupMenu popupMenu =
                    new PopupMenu(this, findViewById(R.id.toolbar));

            popupMenu.getMenuInflater()
                    .inflate(R.menu.account_menu,
                            popupMenu.getMenu());

            popupMenu.show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Đổi toolbar_menu thành menu_home
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }


}