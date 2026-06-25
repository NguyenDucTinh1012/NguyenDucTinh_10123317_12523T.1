package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.SanPhamDTO;
import com.example.quanlycuahangdientu.R;

import java.util.ArrayList;

public class SanPhamAdapter extends RecyclerView.Adapter<SanPhamAdapter.ViewHolder> {

    private Context context;
    private ArrayList<SanPhamDTO> ds;
    private OnItemClickListener listener;

    public SanPhamAdapter(Context context, ArrayList<SanPhamDTO> ds) {
        this.context = context;
        this.ds = ds;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_sanpham, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SanPhamDTO sp = ds.get(position);

        holder.txttenSP.setText(sp.getTenSP());
        holder.txtgiaBan.setText(String.valueOf(sp.getGiaBan()));
        holder.txtsoLuong.setText(String.valueOf(sp.getSoLuong()));
        holder.txtma.setText(sp.getMaSP());

        int resId = context.getResources().getIdentifier(
                sp.getHinhAnh(), "drawable", context.getPackageName()
        );

        holder.imgAnh.setImageResource(
                resId != 0 ? resId : R.drawable.icon_sanpham_default
        );

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(sp);
            }
        });
    }

    @Override
    public int getItemCount() {
        return ds == null ? 0 : ds.size();
    }

    // ===== Click listener =====
    public interface OnItemClickListener {
        void onItemClick(SanPhamDTO sp);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    // ===== ViewHolder =====
    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgAnh;
        TextView txttenSP, txtgiaBan, txtsoLuong, txtma;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgAnh = itemView.findViewById(R.id.imgSanPham);
            txttenSP = itemView.findViewById(R.id.txtTenSP);
            txtgiaBan = itemView.findViewById(R.id.txtGiaBan);
            txtsoLuong = itemView.findViewById(R.id.txtSoLuong);
            txtma = itemView.findViewById(R.id.txtMaSP);
        }
    }
}