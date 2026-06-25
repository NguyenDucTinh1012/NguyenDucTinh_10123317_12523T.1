package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.SearchView;
import android.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.ThuongHieuBUS;
import com.example.quanlycuahangdientu.DTO.ThuongHieuDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityThuongHieuBinding;

import java.util.ArrayList;

public class ThuongHieu extends AppCompatActivity {
    ArrayList<ThuongHieuDTO> dsThuongHieu;
    int viTri = -1;
    String maGoc;
    private ActivityThuongHieuBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityThuongHieuBinding.inflate(getLayoutInflater());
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
        LoadDanhSach();
        SuKienClick();
        SuKien();
    }

    private void SuKien() {
        ThemThuongHieu();
        XoaThuongHieu();
        SuaThuongHieu();
        TimKiem();

    }

    private void SuKienClick() {
        binding.lvThuongHieu.setOnItemClickListener((parent, view, position, id) -> {
            viTri = position;
            ThuongHieuDTO th = dsThuongHieu.get(position);
            maGoc = th.getMaThuongHieu();
            binding.edtMaTH.setText(th.getMaThuongHieu());
            binding.edtTenTH.setText(th.getTenThuongHieu());
            binding.edtMoTa.setText(th.getMoTa());
            view.setSelected(true);
        });
    }

    private void TimKiem() {
        binding.searchThuongHieu.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {

                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        TimKiemDuLieu(query);
                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        if (newText.trim().isEmpty()) {
                            LoadDanhSach(); // hiện lại toàn bộ dữ liệu
                        } else {
                            TimKiemDuLieu(newText);
                        }
                        return true;
                    }
                }
        );
    }
    private void TimKiemDuLieu(String tuKhoa) {
        ThuongHieuBUS thuongHieuBUS = new ThuongHieuBUS(this);

        ArrayList<ThuongHieuDTO> dsTimKiem =
                thuongHieuBUS.timKiemThuongHieu(tuKhoa);

        ArrayList<String> dsHienThi = new ArrayList<>();

        for (ThuongHieuDTO th : dsTimKiem) {
            dsHienThi.add(th.getTenThuongHieu()
                    + "\n"
                    + th.getMoTa());
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        dsHienThi
                );

        binding.lvThuongHieu.setAdapter(adapter);
    }

    private void XoaThuongHieu() {
        binding.btnXoa.setOnClickListener(v -> {
            String ma = binding.edtMaTH.getText().toString();
            if (ma.isEmpty()) {
                ThongBao("Lỗi", "Vui lòng chọn thương hiệu để xóa");
                return;
            }
            new AlertDialog.Builder(ThuongHieu.this).setTitle("Xác nhân.")
                    .setTitle("Xác nhận").setMessage("Bạn có chắc chắn muốn xóa thương hiệu này?")
                    .setPositiveButton("Có", (dialog, which) -> {
                        ThuongHieuBUS thuongHieuBUS = new ThuongHieuBUS(this);
                        thuongHieuBUS.xoaThuongHieu(ma);
                        LoadDanhSach();
                        ThongBao("Thông báo", "Xóa thành công");
                    }).setNegativeButton("Không", null).show();
        });
    }

    private void SuaThuongHieu() {
       binding.btnSua.setOnClickListener(v->{
           String ma = binding.edtMaTH.getText().toString();
           String ten = binding.edtTenTH.getText().toString();
           String moTa = binding.edtMoTa.getText().toString();
           if (ten.isEmpty() || moTa.isEmpty()) {
               ThongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
               return;
           }
           ThuongHieuDTO th = dsThuongHieu.get(viTri);
           th.setMaThuongHieu(ma);
           th.setTenThuongHieu(ten);
           th.setMoTa(moTa);
           if (!ma.equals(maGoc)) {
               ThongBao("Lỗi", "Mã thương hiệu không được sửa");
               return;
           }
           ThuongHieuBUS thuongHieuBUS = new ThuongHieuBUS(this);
           thuongHieuBUS.suaThuongHieu(th);
           ThongBao("Thông báo", "Sửa thành công");
           LoadDanhSach();
       });
    }

    private void ThemThuongHieu() {
        binding.btnThem.setOnClickListener(v->{
            String ma = binding.edtMaTH.getText().toString();
            String ten = binding.edtTenTH.getText().toString();
            String moTa = binding.edtMoTa.getText().toString();
            if (ma.isEmpty() || ten.isEmpty() || moTa.isEmpty()) {
                ThongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }
            ThuongHieuDTO th = new ThuongHieuDTO(ma, ten, moTa);
            ThuongHieuBUS thuongHieuBUS = new ThuongHieuBUS(this);
            if (thuongHieuBUS.KiemTraTrungMa(ma)) {
                ThongBao("Lỗi", "Mã thương hiệu đã tồn tại");
                return;
            }
            thuongHieuBUS.themThuongHieu(th);
            ThongBao("Thông báo", "Thêm thành công");
            LoadDanhSach();
        });
    }

    private void LoadDanhSach() {
        ThuongHieuBUS thuongHieuBUS = new ThuongHieuBUS(this);
        dsThuongHieu = thuongHieuBUS.getAllThuongHieu();
        ArrayList<String> dsHienThi = new ArrayList<>();
        for (ThuongHieuDTO th : dsThuongHieu) {
            String ten = th.getTenThuongHieu();
            dsHienThi.add(th.getTenThuongHieu() + "\n" + th.getMoTa());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dsHienThi);
        binding.lvThuongHieu.setAdapter(adapter);

        // Thiet lap mau sac
        binding.lvThuongHieu.setSelector(android.R.color.holo_blue_light);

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

    public void ThongBao(String tieuDe, String noiDung) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(tieuDe);
        builder.setMessage(noiDung);
        builder.setPositiveButton("OK", null);
        builder.show();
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