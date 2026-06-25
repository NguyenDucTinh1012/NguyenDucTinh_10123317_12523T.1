package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.HoaDonNhapDTO; // Dùng DTO thay vì Activity
import com.example.quanlycuahangdientu.R;

import java.text.DecimalFormat;
import java.util.List;

public class HoaDonNhapAdapter extends RecyclerView.Adapter<HoaDonNhapAdapter.ViewHolder> {
    private Context context;
    private List<HoaDonNhapDTO> hoaDonNhapList;

    public HoaDonNhapAdapter(Context context, List<HoaDonNhapDTO> hoaDonNhapList) {
        this.context = context;
        this.hoaDonNhapList = hoaDonNhapList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Trả về đúng lớp ViewHolder mình tự định nghĩa ở dưới
        View view = LayoutInflater.from(context).inflate(R.layout.item_hoadonnhap, parent, false);
        return new ViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HoaDonNhapDTO hdn = hoaDonNhapList.get(position);
        DecimalFormat df = new DecimalFormat("###,###,###");

        holder.tvMa.setText(hdn.getMaHDN());
        holder.tvNgayNhap.setText("Ngày: " + hdn.getNgayNhap());
        holder.tvNCC.setText("NCC: " + hdn.getTenNCC());
        holder.tvNV.setText("NV lập: " + hdn.getTenNhanVien());
        holder.tvTongTien.setText("Tổng tiền: " + df.format(hdn.getTongTien()) + " đ");

        // XỬ LÝ CLICK ĐỂ XEM CHI TIẾT
        holder.itemView.setOnClickListener(v -> {
            // Lưu ý: Đảm bảo class ChiTietHDN của bạn đúng package
            Intent intent = new Intent(context, com.example.quanlycuahangdientu.UI.ChiTietHDN.class);
            intent.putExtra("MaHDN", hdn.getMaHDN()); // Gửi mã HDN sang
            context.startActivity(intent);
        });
    };



    @Override
    public int getItemCount() {
        return hoaDonNhapList.size();
    }

    // Lớp ViewHolder dùng để ánh xạ các View từ file XML
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMa, tvNgayNhap, tvNCC, tvNV, tvTongTien;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMa = itemView.findViewById(R.id.tvMa);
            tvNgayNhap = itemView.findViewById(R.id.tvNgayNhap);
            tvNCC = itemView.findViewById(R.id.tvNCC);
            tvNV = itemView.findViewById(R.id.tvNV);
            tvTongTien = itemView.findViewById(R.id.tvTongTien);
        }
    }
}