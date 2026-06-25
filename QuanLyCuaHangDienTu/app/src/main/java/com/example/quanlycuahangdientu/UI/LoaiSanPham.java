package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.PopupMenu;
import android.widget.PopupWindow;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;

import com.example.quanlycuahangdientu.BUS.LoaiSanPhamBUS;
import com.example.quanlycuahangdientu.DTO.LoaiSanPhamDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityLoaiSanPhamBinding;

import java.util.ArrayList;

public class LoaiSanPham extends AppCompatActivity {
    Toolbar toolbar;
    private ArrayList<LoaiSanPhamDTO> dsLoaiSP;
    private int viTri = -1;
    private ActivityLoaiSanPhamBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityLoaiSanPhamBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(R.drawable.icon_menu);
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MoToolbar();
        HienThiDanhSach();
        XuLySuKien();
    }

    private void HienThiDanhSach() {
        LoaiSanPhamBUS loaiSanPhamBUS = new LoaiSanPhamBUS(this);

        // BƯỚC QUAN TRỌNG: Gán dữ liệu vào biến dsLoaiSP để tránh lỗi Crash khi click
        dsLoaiSP = loaiSanPhamBUS.getAllLoaiSP();

        // Tạo danh sách chuỗi để hiển thị lên ListView cho đẹp
        ArrayList<String> dsHienThi = new ArrayList<>();
        for (LoaiSanPhamDTO lsp : dsLoaiSP) {
            dsHienThi.add(lsp.getTenLoai() + "\n" + lsp.getMoTa());
        }

        // Đổ danh sách chuỗi vào Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dsHienThi
        );
        binding.lvLoaiSP.setAdapter(adapter);

        // Thiết lập màu sắc khi chọn (Dùng màu mặc định của hệ thống)
        binding.lvLoaiSP.setSelector(android.R.color.holo_blue_light);
    }

    public void XuLySuKien() {
        SuKienClick();
        ThemLoaiSP();
        SuaLoaiSP();
        XoaLoaiSP();
        TimKiem();
    }

    private void TimKiem() {
       binding.btnTim.setOnClickListener(v->{
           String tuKhoa = binding.edtTimKiem.getText().toString();
           if (tuKhoa.isEmpty()) {
               ThongBao("Lỗi", "Vui lòng nhập từ khóa tìm kiếm");
               return;
           }
           LoaiSanPhamBUS loaiSanPhamBUS = new LoaiSanPhamBUS(this);
           ArrayList<LoaiSanPhamDTO> dsTimKiem = loaiSanPhamBUS.timKiemLoaiSP(tuKhoa);
           ArrayList<String> dsHienThi = new ArrayList<>();
           for (LoaiSanPhamDTO lsp : dsTimKiem) {
               dsHienThi.add(lsp.getTenLoai() + "\n" + lsp.getMoTa());
           }
           ArrayAdapter<String> adapter = new ArrayAdapter<>(
                   this,
                   android.R.layout.simple_list_item_1,
                   dsHienThi
           );
           binding.lvLoaiSP.setAdapter(adapter);
       });

    }

    private void XoaLoaiSP() {
        binding.btnXoa.setOnClickListener(v -> {
            String ma = binding.edtMaLoai.getText().toString();
            if (ma.isEmpty()) {
                ThongBao("Lỗi", "Vui lòng chọn loại sản phẩm để xóa");
                return;
            }
            new AlertDialog.Builder(LoaiSanPham.this).setTitle("Xác nhân.")
                    .setMessage("Bạn có chắc chắn muốn xóa loại sản phẩm này?")
                    .setPositiveButton("Có",
                            (dialog, which) -> {
                                LoaiSanPhamBUS loaiSanPhamBUS = new LoaiSanPhamBUS(this);
                                loaiSanPhamBUS.XoaLoaiSP(ma);
                                HienThiDanhSach();
                                ThongBao("Thông báo", "Xóa thành công");

                            }).setNegativeButton("Không", null).show();
        });
    }

    private void SuaLoaiSP() {
        binding.btnSua.setOnClickListener(v -> {
            String tenLoai = binding.edtTenLoai.getText().toString();
            String moTa = binding.edtMoTa.getText().toString();
            if (tenLoai.isEmpty() || moTa.isEmpty()) {
                ThongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }
            LoaiSanPhamDTO lsp = dsLoaiSP.get(viTri);
            lsp.setTenLoai(tenLoai);
            lsp.setMoTa(moTa);
            LoaiSanPhamBUS loaiSanPhamBUS = new LoaiSanPhamBUS(this);
            loaiSanPhamBUS.SuaLoaiSP(lsp);
            HienThiDanhSach();
            ThongBao("Thông báo", "Sửa thành công");
        });
    }

    private void ThemLoaiSP() {
        binding.btnThem.setOnClickListener(v -> {
            String maLoai = binding.edtMaLoai.getText().toString();
            String tenLoai = binding.edtTenLoai.getText().toString();
            String moTa = binding.edtMoTa.getText().toString();
            if (maLoai.isEmpty() || tenLoai.isEmpty() || moTa.isEmpty()) {
                ThongBao("Lỗi", "Vui lòng nhập đầy đủ thông tin");
                return;
            }
            LoaiSanPhamDTO lsp = new LoaiSanPhamDTO(maLoai, tenLoai, moTa);
            LoaiSanPhamBUS loaiSanPhamBUS = new LoaiSanPhamBUS(this);
            if (loaiSanPhamBUS.kiemTraTrungMa(maLoai)) {
                ThongBao("Lỗi", "Mã loại đã tồn tại");
                return;
            }
            loaiSanPhamBUS.ThemLoaiSP(lsp);
            HienThiDanhSach();
            ThongBao("Thông báo", "Thêm thành công");
        });
    }

    private void SuKienClick() {
        binding.lvLoaiSP.setOnItemClickListener((parent, view, position, id) -> {
            // Lưu vị trí dòng được chọn
            viTri = position;

            // Lấy đối tượng từ danh sách đã được khởi tạo ở HienThiDanhSach
            LoaiSanPhamDTO lsp = dsLoaiSP.get(position);

            // Hiển thị lên EditText
            binding.edtMaLoai.setText(lsp.getMaLoai());
            binding.edtTenLoai.setText(lsp.getTenLoai());
            binding.edtMoTa.setText(lsp.getMoTa());
            //  đổi màu trực tiếp View được click nếu muốn
            view.setSelected(true);
        });
    }

    public void ThongBao(String tieuDe, String noiDung) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(tieuDe);
        builder.setMessage(noiDung);
        builder.setPositiveButton("OK", null);
        builder.show();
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