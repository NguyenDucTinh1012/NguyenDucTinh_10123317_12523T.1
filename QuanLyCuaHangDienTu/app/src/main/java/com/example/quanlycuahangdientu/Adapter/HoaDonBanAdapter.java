package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.HoaDonBanDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.UI.ChiTietHDB;

import java.text.DecimalFormat;
import java.util.List;

public class HoaDonBanAdapter extends RecyclerView.Adapter<HoaDonBanAdapter.ViewHolder> {

    private Context context;
    private List<HoaDonBanDTO> hoaDonBanList;

    public HoaDonBanAdapter(Context context, List<HoaDonBanDTO> hoaDonBanList) {
        this.context = context;
        this.hoaDonBanList = hoaDonBanList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_hoadonban, parent, false);
        return new ViewHolder(view);
    }

    // Cập nhật trong HoaDonBanAdapter.java

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HoaDonBanDTO hdb = hoaDonBanList.get(position);
        DecimalFormat df = new DecimalFormat("###,###,###");

        holder.tvMa.setText(hdb.getMaHDB());
        holder.tvNgayBan.setText("Ngày: " + hdb.getNgayBan());
        holder.tvKH.setText("Khách hàng: " + hdb.getTenKhachHang());
        holder.tvNV.setText("Nhân viên: " + hdb.getTenNhanVien());
        holder.tvTongTien.setText("Tổng tiền: " + df.format(hdb.getTongTien()) + " đ");

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ChiTietHDB.class);
            intent.putExtra("MaHDB", hdb.getMaHDB());
            v.getContext().startActivity(intent);
        });
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvMa, tvNgayBan, tvKH, tvNV, tvTongTien;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ánh xạ chính xác theo ID trong XML mới
            tvMa = itemView.findViewById(R.id.tvMaHDB);
            tvNgayBan = itemView.findViewById(R.id.tvNgayBan);
            tvKH = itemView.findViewById(R.id.tvKhachHang);
            tvNV = itemView.findViewById(R.id.tvNhanVien);
            tvTongTien = itemView.findViewById(R.id.tvTongTien);
        }
    }

    @Override
    public int getItemCount() {
        return hoaDonBanList.size();
    }


}