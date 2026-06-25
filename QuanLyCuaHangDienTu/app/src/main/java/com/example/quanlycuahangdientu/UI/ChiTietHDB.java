package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.quanlycuahangdientu.Adapter.ChiTietHoaDonBanAdapter;
import com.example.quanlycuahangdientu.BUS.HoaDonBanBUS;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonBanDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityChiTietHdbBinding;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class ChiTietHDB extends AppCompatActivity {
    private ActivityChiTietHdbBinding binding; // Khai báo binding
    private HoaDonBanBUS hdbBUS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // BƯỚC 1: Khởi tạo ViewBinding (QUAN TRỌNG)
        binding = ActivityChiTietHdbBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot()); // Sử dụng binding.getRoot() thay vì R.layout...

        // Đảm bảo id "main" tồn tại trong activity_chi_tiet_hdb.xml
        if (binding.getRoot().getId() != View.NO_ID) {
            ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }


        hdbBUS = new HoaDonBanBUS(this);
        String maHDB = getIntent().getStringExtra("MaHDB");

        if (maHDB != null) {
            loadData(maHDB);
        } else {
            Toast.makeText(this, "Không tìm thấy mã hóa đơn", Toast.LENGTH_SHORT).show();
            finish();
        }

        // Sự kiện nút quay lại trên Toolbar
        binding.toolbar.setNavigationOnClickListener(v -> finish());
        XoaHoaDon();
    }

    private void XoaHoaDon() {
        binding.btnXoaHDB.setOnClickListener(v->{
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc chắn muốn xóa hóa đơn này?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        if (hdbBUS.xoaHoaDon(binding.tvMaHDB.getText().toString())) {
                            Toast.makeText(this, "Đã xóa hóa đơn thành công", Toast.LENGTH_SHORT).show();
                            finish(); // Quay lại màn hình danh sách
                        } else {
                            Toast.makeText(this, "Lỗi khi xóa hóa đơn", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Hủy", null).show();
        });
    }


    private void loadData(String maHDB) {

        HoaDonBanDTO hdb = hdbBUS.getHoaDonByMa(maHDB);

        if (hdb == null) {
            Toast.makeText(this, "Không tìm thấy hóa đơn", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        binding.tvMaHDB.setText(hdb.getMaHDB());
        binding.tvNgayBan.setText(hdb.getNgayBan());
        binding.tvKhachHang.setText(hdb.getTenKhachHang());
        binding.tvNhanVien.setText(hdb.getTenNhanVien());

        binding.tvSDT.setText(
                hdb.getMaKH() != null ? hdb.getMaKH() : "N/A"
        );

        binding.tvDiaChi.setText(
                hdb.getMaNV() != null ? hdb.getMaNV() : "N/A"
        );

        ArrayList<ChiTietHoaDonBanDTO> dsCT = hdbBUS.getChiTietByMa(maHDB);

        if (dsCT == null) dsCT = new ArrayList<>();

        ChiTietHoaDonBanAdapter adapter =
                new ChiTietHoaDonBanAdapter(this, dsCT);

        binding.rvChiTietHDB.setLayoutManager(
                new LinearLayoutManager(this)
        );

        binding.rvChiTietHDB.setAdapter(adapter);

        double tong = 0;
        for (ChiTietHoaDonBanDTO ct : dsCT) {
            tong += ct.getSoLuong() * ct.getDonGia();
        }

        binding.tvTongTien.setText(
                new java.text.DecimalFormat("###,###,###").format(tong) + " VNĐ"
        );
    }
}

