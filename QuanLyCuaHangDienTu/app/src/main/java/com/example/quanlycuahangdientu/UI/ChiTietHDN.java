package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.quanlycuahangdientu.Adapter.ChiTietHoaDonNhapAdapter;
import com.example.quanlycuahangdientu.DAL.HoaDonNhapDAL;
import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonNhapDTO;
import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO;
import com.example.quanlycuahangdientu.databinding.ActivityChiTietHdnBinding;
import java.text.DecimalFormat;
import java.util.ArrayList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Environment;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class ChiTietHDN extends AppCompatActivity {
    private ActivityChiTietHdnBinding binding;
    private HoaDonNhapDAL hdnDAL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChiTietHdnBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        hdnDAL = new HoaDonNhapDAL(this);

        // 1. Nhận mã từ Intent gửi sang
        String maHDN = getIntent().getStringExtra("MaHDN");

        if (maHDN != null) {
            loadData(maHDN);
            handleEvents(maHDN); // ⭐ THÊM DÒNG NÀY
        }
    }

    private void handleEvents(String maHDN) {
        // Xử lý nút Xóa
        binding.btnXoaDS.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc chắn muốn xóa hóa đơn này và hoàn tác số lượng kho?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        if (hdnDAL.xoaHoaDonNhapFull(maHDN)) {
                            Toast.makeText(this, "Đã xóa hóa đơn thành công", Toast.LENGTH_SHORT).show();
                            finish(); // Quay lại màn hình danh sách
                        } else {
                            Toast.makeText(this, "Lỗi khi xóa hóa đơn", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });

        // Xử lý nút In PDF
        binding.btnInPDF.setOnClickListener(v -> {
            inHoaDonPDF(maHDN);
        });
    }

    private void inHoaDonPDF(String maHDN) {
        HoaDonNhapDTO hd = hdnDAL.getHoaDonByMa(maHDN);
        ArrayList<ChiTietHoaDonNhapDTO> ds = hdnDAL.getChiTietByMa(maHDN);

        if (hd == null) return;

        PdfDocument pdfDocument = new PdfDocument();
        Paint paint = new Paint();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(595, 842, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        Canvas canvas = page.getCanvas();

        // Vẽ nội dung PDF (đây là ví dụ đơn giản)
        paint.setTextSize(20);
        paint.setFakeBoldText(true);
        canvas.drawText("HÓA ĐƠN NHẬP HÀNG", 200, 50, paint);

        paint.setTextSize(14);
        paint.setFakeBoldText(false);
        canvas.drawText("Mã HD: " + hd.getMaHDN(), 50, 100, paint);
        canvas.drawText("Ngày nhập: " + hd.getNgayNhap(), 50, 120, paint);
        canvas.drawText("Nhà cung cấp: " + hd.getTenNCC(), 50, 140, paint);
        canvas.drawText("Nhân viên: " + hd.getTenNhanVien(), 50, 160, paint);

        canvas.drawLine(50, 180, 550, 180, paint);
        canvas.drawText("Sản phẩm", 50, 200, paint);
        canvas.drawText("SL", 350, 200, paint);
        canvas.drawText("Đơn giá", 400, 200, paint);
        canvas.drawText("Thành tiền", 480, 200, paint);

        int y = 230;
        DecimalFormat df = new DecimalFormat("###,###");
        for (ChiTietHoaDonNhapDTO ct : ds) {
            canvas.drawText(ct.getTenSP(), 50, y, paint);
            canvas.drawText(String.valueOf(ct.getSoLuong()), 350, y, paint);
            canvas.drawText(df.format(ct.getDonGiaNhap()), 400, y, paint);
            canvas.drawText(df.format(ct.getSoLuong() * ct.getDonGiaNhap()), 480, y, paint);
            y += 30;
        }

        canvas.drawLine(50, y, 550, y, paint);
        canvas.drawText("TỔNG TIỀN: " + df.format(hd.getTongTien()) + " VNĐ", 350, y + 40, paint);

        pdfDocument.finishPage(page);

        // Lưu file vào thư mục Download
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "HoaDon_" + maHDN + ".pdf");
        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            Toast.makeText(this, "Đã xuất PDF tại: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            Toast.makeText(this, "Lỗi in PDF: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        pdfDocument.close();
    }
    private void loadData(String ma) {
        DecimalFormat df = new DecimalFormat("###,###,###");

        // 2. Hiển thị thông tin Hóa đơn (Phần trên)
        HoaDonNhapDTO hd = hdnDAL.getHoaDonByMa(ma);
        if (hd != null) {
            binding.tvMaHDN.setText("Mã hóa đơn: " + hd.getMaHDN());
            binding.tvNgayNhap.setText("Ngày nhập: " + hd.getNgayNhap());
            binding.tvNhaCungCap.setText("Nhà cung cấp: " + hd.getTenNCC()); // ĐÃ CÓ NCC
            binding.tvNhanVien.setText("Nhân viên: " + hd.getTenNhanVien()); // ĐÃ CÓ NV
            binding.tvTongTien.setText(df.format(hd.getTongTien()) + " VNĐ");
        }

        // 3. Hiển thị danh sách sản phẩm (Phần dưới)
        ArrayList<ChiTietHoaDonNhapDTO> dsChiTiet = hdnDAL.getChiTietByMa(ma);
        ChiTietHoaDonNhapAdapter adapter = new ChiTietHoaDonNhapAdapter(this, dsChiTiet);

        binding.rvChiTietHDN.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChiTietHDN.setAdapter(adapter);
    }
}