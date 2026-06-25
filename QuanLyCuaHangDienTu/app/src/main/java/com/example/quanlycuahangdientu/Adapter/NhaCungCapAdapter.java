package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.NhaCungCapDTO;
import com.example.quanlycuahangdientu.R;

import java.util.ArrayList;

public class NhaCungCapAdapter extends RecyclerView.Adapter<NhaCungCapAdapter.ViewHolder> {
    private ArrayList<NhaCungCapDTO> ds;
    private OnItemClickListener listener;
    private Context context;
    public NhaCungCapAdapter( Context context, ArrayList<NhaCungCapDTO> ds)  {
        this.context = context;
        this.ds = ds;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtCongTy, txtMaNCC, txtSDT;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtCongTy = itemView.findViewById(R.id.txtCongTy);
            txtMaNCC = itemView.findViewById(R.id.txtMaNCC);
            txtSDT = itemView.findViewById(R.id.txtSDT);
        }
    }
    @NonNull
    @Override
    public NhaCungCapAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_nha_cung_cap, parent, false);
        return new NhaCungCapAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NhaCungCapDTO ncc = ds.get(position);

        holder.txtCongTy.setText("🏢 " + ncc.getTenNCC());
        holder.txtMaNCC.setText("📌 Mã: " + ncc.getMaNCC());
        holder.txtSDT.setText("📞 " + ncc.getSoDienThoai());

        holder.itemView.setOnClickListener(v -> {
            if(listener != null){
                listener.onItemClick(ncc);
            }
        });
    }


    @Override
    public int getItemCount() {
        return ds.size();
    }
    public interface OnItemClickListener{
        void onItemClick(NhaCungCapDTO ncc);
    }
    public void setOnItemClickListener(OnItemClickListener listener){
        this.listener = listener;
    }
}
