package com.example.quanlycuahangdientu.UI;

import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.BUS.NhaCungCapBUS;
import com.example.quanlycuahangdientu.DAL.NhaCungCapDAL;
import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityChiTietNhaCungCapBinding;

import java.util.ArrayList;

public class chiTietNhaCungCap extends AppCompatActivity {
    private ActivityChiTietNhaCungCapBinding binding;
    NhaCungCapBUS nccbus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityChiTietNhaCungCapBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        DoDuLieuSPinner();
        NhanDuLieu();
        XuLySuKien();
    }

    private void XuLySuKien() {
        Them();
        Sua();
        Xoa();
        LamMoi();
    }

    private void LamMoi() {
        binding.btnLamMoi.setOnClickListener(v->{
            binding.edtMaNCC.setText("");
            binding.edtTenNCC.setText("");
            binding.edtDiaChi.setText("");
            binding.edtSDT.setText("");
            binding.edtEmail.setText("");
            binding.edtNguoiDaiDien.setText("");
            binding.edtMaSoThue.setText("");
            binding.spTrangThai.setSelection(0);
            binding.edtGhiChu.setText("");

        });
    }

    private void Xoa() {
        binding.btnXoa.setOnClickListener(v->{
            String maNCC = binding.edtMaNCC.getText().toString();
            if(maNCC.isEmpty()){
                thongBao("Thông báo", "Vui lòng nhập mã nhà cung cấp");
                return;
            }
            nccbus = new NhaCungCapBUS(this);
            AlertDialog.Builder al = new AlertDialog.Builder(this);
            al.setTitle("Thông báo");
            al.setMessage("Bạn có chắc chắn muốn xóa nhà cung cấp này?");
            al.setPositiveButton("Có", (dialog, which) -> {
                nccbus.XoaNhaCungCap(maNCC);
                binding.edtMaNCC.setText("");
                binding.edtTenNCC.setText("");
                binding.edtDiaChi.setText("");
                binding.edtSDT.setText("");
                binding.edtEmail.setText("");
                binding.edtNguoiDaiDien.setText("");
                binding.edtMaSoThue.setText("");
                binding.spTrangThai.setSelection(0);
                binding.edtGhiChu.setText("");
                binding.edtMaNCC.setEnabled(true);
                thongBao("Thông báo", "Xóa thành công");
            }).setNegativeButton("Không", null);;
            al.show();

        });

    }

    private void Sua() {
        binding.btnSua.setOnClickListener(v->{
            String maNCC = binding.edtMaNCC.getText().toString();
            String tenNCC = binding.edtTenNCC.getText().toString();
            String diaChi = binding.edtDiaChi.getText().toString();
            String sdt = binding.edtSDT.getText().toString();
            String email = binding.edtEmail.getText().toString();
            String nguoiDaiDien = binding.edtNguoiDaiDien.getText().toString();
            String maSoThue = binding.edtMaSoThue.getText().toString();
            String trangThai = binding.spTrangThai.getSelectedItem().toString();
            String ghiChu = binding.edtGhiChu.getText().toString();
            if(maNCC.isEmpty() || tenNCC.isEmpty() || diaChi.isEmpty() || sdt.isEmpty() || email.isEmpty() || nguoiDaiDien.isEmpty() || maSoThue.isEmpty() || trangThai.isEmpty() ){
                thongBao("Thông báo", "Vui lòng nhập đầy đủ thông tin");
                return;
            }
            if(!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
                thongBao("Thông báo", "Email không hợp lệ");
                return;
            }
            if(!maSoThue.matches("\\d+")){
                thongBao("Thông báo", "Mã số thuế không hợp lệ");
                return;
            }
            if(trangThai.equals("Chọn trạng thái")){
                thongBao("Thông báo", "Vui lòng chọn trạng thái");
                return;
            }
            if(sdt.length() !=10 || !sdt.matches("\\d+") || !sdt.startsWith("0")){
                thongBao("Thông báo", "Số diện thọa  không hợp lệ");
                return;
            }
            NhaCungCapDTO ncc = new NhaCungCapDTO(maNCC, tenNCC, diaChi, sdt, email, nguoiDaiDien, maSoThue, trangThai, ghiChu);
            nccbus = new NhaCungCapBUS(this);
            nccbus.SuaNhaCungCap(ncc);
            thongBao("Thông báo", "Sửa thành công");
        });

    }

    private void Them() {
        binding.btnThem.setOnClickListener(v->{
            String maNCC = binding.edtMaNCC.getText().toString();
            String tenNCC = binding.edtTenNCC.getText().toString();
            String diaChi = binding.edtDiaChi.getText().toString();
            String sdt = binding.edtSDT.getText().toString();
            String email = binding.edtEmail.getText().toString();
            String nguoiDaiDien = binding.edtNguoiDaiDien.getText().toString();
            String maSoThue = binding.edtMaSoThue.getText().toString();
            String trangThai = binding.spTrangThai.getSelectedItem().toString();
            String ghiChu = binding.edtGhiChu.getText().toString();
            if(maNCC.isEmpty() || tenNCC.isEmpty() || diaChi.isEmpty() || sdt.isEmpty() || email.isEmpty() || nguoiDaiDien.isEmpty() || maSoThue.isEmpty() || trangThai.isEmpty() || ghiChu.isEmpty()){
                thongBao("Thông báo", "Vui lòng nhập đầy đủ thông tin");
                return;
            }

           if(!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")){
               thongBao("Thông báo", "Email không hợp lệ");
               return;
           }
           if(!maSoThue.matches("\\d+")){
               thongBao("Thông báo", "Mã số thuế không hợp lệ");
               return;
           }
           if(trangThai.equals("Chọn trạng thái")){
               thongBao("Thông báo", "Vui lòng chọn trạng thái");
               return;
           }
           if(sdt.length() !=10 || !sdt.matches("\\d+") || !sdt.startsWith("0")){
               thongBao("Thông báo", "Số diện thọa  không hợp lệ");
               return;
           }
            NhaCungCapDTO ncc = new NhaCungCapDTO(maNCC, tenNCC, diaChi, sdt, email, nguoiDaiDien, maSoThue, trangThai, ghiChu);
          nccbus = new NhaCungCapBUS(this);
          if(nccbus.KiemTraTrungMa(maNCC)){
              thongBao("Thông báo", "Mã nhà cung cấp đã tồn tại");
          }else {
              nccbus.ThemNhaCungCap(ncc);
          }
            thongBao("Thông báo", "Thêm thành công");
        });

    }

    private void NhanDuLieu() {
        String maNCC = getIntent().getStringExtra("MANCC");

        // Kiểm tra nếu maNCC khác null thì mới là chế độ "Xem/Sửa"
        if (maNCC != null) {
            NhaCungCapDAL dal = new NhaCungCapDAL(this);
            NhaCungCapDTO ncc = dal.LayNhaCungCapTheoMa(maNCC);

            if (ncc != null) {
                binding.edtMaNCC.setText(ncc.getMaNCC());
                binding.edtMaNCC.setEnabled(false); // Khóa mã lại không cho sửa
                binding.edtTenNCC.setText(ncc.getTenNCC());
                binding.edtDiaChi.setText(ncc.getDiaChi());
                binding.edtSDT.setText(ncc.getSoDienThoai());
                binding.edtEmail.setText(ncc.getEmail());
                binding.edtNguoiDaiDien.setText(ncc.getNguoiDaiDien());
                binding.edtMaSoThue.setText(ncc.getMaSoThue());
                binding.edtGhiChu.setText(ncc.getGhiChu());

                // Sửa lại logic chọn Spinner
                // 0: Chọn trạng thái, 1: Đang hợp tác, 2: Đã ngừng hợp tác
                if ("Đang hợp tác".equals(ncc.getTrangThai())) {
                    binding.spTrangThai.setSelection(1);
                } else if ("Đã ngừng hợp tác".equals(ncc.getTrangThai())) {
                    binding.spTrangThai.setSelection(2);
                } else {
                    binding.spTrangThai.setSelection(0);
                }
            }
        } else {
            // Chế độ THÊM MỚI: Có thể đổi tiêu đề Toolbar thành "Thêm nhà cung cấp"
            setTitle("Thêm nhà cung cấp");
        }
    }
private void thongBao(String tieuDe, String thongBao){
    AlertDialog.Builder al = new AlertDialog.Builder(this);
    al.setTitle(tieuDe);
    al.setMessage(thongBao);
    al.setPositiveButton("OK", null);
    al.show();
}
    private void DoDuLieuSPinner() {
        ArrayList<String> arr = new ArrayList<>();
        arr.add("Chọn trạng thái");
        arr.add("Đang hợp tác");
        arr.add("Đã ngừng hợp tác");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, arr);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spTrangThai.setAdapter(adapter);
    }
}