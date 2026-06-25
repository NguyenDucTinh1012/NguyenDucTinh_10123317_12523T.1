package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.NhanVienDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.UI.SuaNhanVien;

import java.util.ArrayList;

public class NhanVienAdapter
        extends RecyclerView.Adapter<NhanVienAdapter.ViewHolder> {

    private Context context;
    private ArrayList<NhanVienDTO> ds;

    public NhanVienAdapter(Context context,
                           ArrayList<NhanVienDTO> ds) {
        this.context = context;
        this.ds = ds;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgAnh;
        TextView txtTen, txtVaiTro;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgAnh = itemView.findViewById(R.id.imgAnh);
            txtTen = itemView.findViewById(R.id.txtTen);
            txtVaiTro = itemView.findViewById(R.id.txtVaiTro);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_nhanvien,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        NhanVienDTO nv = ds.get(position);

        holder.txtTen.setText(nv.getHoTen());
        holder.txtVaiTro.setText(nv.getVaiTro());
        // --- THÊM ĐOẠN CODE NÀY ĐỂ HIỂN THỊ ẢNH ---
        if (nv.getAnh() != null && !nv.getAnh().isEmpty()) {
            int resId = context.getResources().getIdentifier(nv.getAnh(), "drawable", context.getPackageName());
            if (resId != 0) {
                holder.imgAnh.setImageResource(resId);
            } else {
                // Nếu không tìm thấy ảnh, hiện ảnh mặc định
                holder.imgAnh.setImageResource(R.drawable.icon_nhanvien_default);
            }
        } else {
            holder.imgAnh.setImageResource(R.drawable.icon_nhanvien_default);
        }

        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(context, SuaNhanVien.class);

            intent.putExtra("MANV", nv.getMaNV());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return ds.size();
    }
}