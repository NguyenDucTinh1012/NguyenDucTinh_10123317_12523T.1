package com.example.quanlycuahangdientu.UI;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.BaoCaoBUS;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityBaoCaoBinding;

import java.text.DecimalFormat;
import java.util.Calendar;

public class BaoCao extends AppCompatActivity {
    private ActivityBaoCaoBinding binding;
    BaoCaoBUS baoCaoBUS;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityBaoCaoBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationIcon(R.drawable.icon_menu);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        MoToolbar();
        baoCaoBUS = new BaoCaoBUS(this);
        binding.edtTuNgay.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            DatePickerDialog dialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {

                        String ngay =
                                year + "-" +
                                        String.format("%02d", month + 1) + "-" +
                                        String.format("%02d", dayOfMonth);

                        binding.edtTuNgay.setText(ngay);

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dialog.show();
        });
        binding.edtDenNgay.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            DatePickerDialog dialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {

                        String ngay =
                                year + "-" +
                                        String.format("%02d", month + 1) + "-" +
                                        String.format("%02d", dayOfMonth);

                        binding.edtDenNgay.setText(ngay);

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dialog.show();
        });
        binding.btnThongKe.setOnClickListener(v -> {

            String tuNgay = binding.edtTuNgay.getText().toString().trim();
            String denNgay = binding.edtDenNgay.getText().toString().trim();

            if(tuNgay.isEmpty() || denNgay.isEmpty()){
                Toast.makeText(this,
                        "Chọn khoảng thời gian",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double doanhThu =
                    baoCaoBUS.getTongDoanhThu(tuNgay, denNgay);

            int tongHoaDon =
                    baoCaoBUS.getTongHoaDon(tuNgay, denNgay);

            int tongSanPham =
                    baoCaoBUS.getTongSanPham(tuNgay, denNgay);

            DecimalFormat df = new DecimalFormat("###,###,###");

            binding.tvDoanhThu.setText(
                    df.format(doanhThu) + " VNĐ");

            binding.tvSoHoaDon.setText(
                    String.valueOf(tongHoaDon));

            binding.tvTongSanPham.setText(
                    String.valueOf(tongSanPham));
        });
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