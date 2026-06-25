package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonBanDTO;
import com.example.quanlycuahangdientu.R;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class ChiTietHoaDonBanAdapter extends RecyclerView.Adapter<ChiTietHoaDonBanAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ChiTietHoaDonBanDTO> list;


    public interface OnDataChangeListener {
        void onChange();
    }
    public interface OnItemClickListener {
        void onDeleteClick(int position);
    }

    private ChiTietHoaDonBanAdapter.OnItemClickListener listener;

    public void setOnItemClickListener(ChiTietHoaDonBanAdapter.OnItemClickListener listener) {
        this.listener = listener;
    }
    public ChiTietHoaDonBanAdapter(Context context, ArrayList<ChiTietHoaDonBanDTO> list) {
        this.context = context;
        this.list = list;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_chitiethdb, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChiTietHoaDonBanDTO item = list.get(position);
        DecimalFormat df = new DecimalFormat("###,###,###");

        holder.tvTenSP.setText(item.getTenSP());
        holder.tvSoLuong.setText("Số lượng: " + item.getSoLuong());
        holder.tvDonGia.setText("Đơn giá: " + df.format(item.getDonGia()) + " đ");

        double thanhTien = item.getSoLuong() * item.getDonGia();
        holder.tvThanhTien.setText("Thành tiền: " + df.format(thanhTien) + " đ");
        // Xử lý nút xóa
        holder.btnXoa.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(position);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTenSP, tvSoLuong, tvDonGia, tvThanhTien;
        ImageButton btnXoa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTenSP = itemView.findViewById(R.id.tvTenSP);
            tvSoLuong = itemView.findViewById(R.id.tvSoLuong);
            tvDonGia = itemView.findViewById(R.id.tvDonGia);
            tvThanhTien = itemView.findViewById(R.id.tvThanhTien);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}