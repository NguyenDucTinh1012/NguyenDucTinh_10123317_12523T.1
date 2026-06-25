package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.KhachHangDTO;
import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;
import com.example.quanlycuahangdientu.R;

import java.util.ArrayList;

public class KhachHangAdapter extends RecyclerView.Adapter<KhachHangAdapter.ViewHolder>  {
    private ArrayList<KhachHangDTO> ds;
    private KhachHangAdapter.OnItemClickListener listener;
    private Context context;
    public KhachHangAdapter( Context context, ArrayList<KhachHangDTO> ds)  {
        this.context = context;
        this.ds = ds;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTenKH, txtMaKH, txtSDT;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTenKH = itemView.findViewById(R.id.txtTenKH);
            txtMaKH = itemView.findViewById(R.id.txtMaKH);
            txtSDT = itemView.findViewById(R.id.txtSDT);}
    }
    @NonNull
    @Override
    public KhachHangAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_khachhang, parent, false);
        return new KhachHangAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KhachHangAdapter.ViewHolder holder, int position) {
        KhachHangDTO kh = ds.get(position);
        holder.txtTenKH.setText("👤 " + kh.getHoTen());
        holder.txtMaKH.setText("🆔 " + kh.getMaKH());
        holder.txtSDT.setText("📞 " + kh.getSoDienThoai());
        holder.itemView.setOnClickListener(v -> {
            if(listener != null){
                listener.onItemClick(kh);
            }
        });
    }

    @Override
    public int getItemCount() {
       return ds.size();
    }

    public interface OnItemClickListener{
        void onItemClick(KhachHangDTO kh);
    }
    public void setOnItemClickListener(KhachHangAdapter.OnItemClickListener listener){
        this.listener =  listener;
    }
}
