package com.example.quanlycuahangdientu.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlycuahangdientu.DTO.ChiTietHoaDonNhapDTO;
import com.example.quanlycuahangdientu.R;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class ChiTietHoaDonNhapAdapter extends RecyclerView.Adapter<ChiTietHoaDonNhapAdapter.ViewHolder> {
    private ArrayList<ChiTietHoaDonNhapDTO> chiTietHoaDonNhapList;
    private Context context;
    public ChiTietHoaDonNhapAdapter(Context context, ArrayList<ChiTietHoaDonNhapDTO> chiTietHoaDonNhapList) {
        this.context = context;
        this.chiTietHoaDonNhapList = chiTietHoaDonNhapList;
    }
    public interface OnItemClickListener {
        void onDeleteClick(int position);
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
    @NonNull
    @Override
    public ChiTietHoaDonNhapAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chitiethoadonnhap, parent, false);
        return new ViewHolder(view); // Phải là ViewHolder (lớp con bạn định nghĩa ở dưới)
    }


    @Override
    public void onBindViewHolder(@NonNull ChiTietHoaDonNhapAdapter.ViewHolder holder, int position) {
        ChiTietHoaDonNhapDTO item = chiTietHoaDonNhapList.get(position);
        DecimalFormat df = new DecimalFormat("###,###,###");

        holder.txtTenSP.setText(item.getTenSP());
        holder.txtSoLuong.setText("Số lượng: " + item.getSoLuong());
        holder.txtDonGia.setText("Giá: " + df.format(item.getDonGiaNhap()) + " đ");
        holder.txtThanhTien.setText("Thành tiền: " + df.format(item.getSoLuong() * item.getDonGiaNhap()) + " đ");

        // Xử lý nút xóa
        holder.btnXoa.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(position);
            }
        });
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTenSP, txtSoLuong, txtDonGia, txtThanhTien;
        ImageButton btnXoa; // Thêm nút xóa

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTenSP = itemView.findViewById(R.id.tvTenSP);
            txtSoLuong = itemView.findViewById(R.id.tvSoLuong);
            txtDonGia = itemView.findViewById(R.id.tvDonGiaNhap);
            txtThanhTien = itemView.findViewById(R.id.tvThanhTien);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }

    @Override
    public int getItemCount() {
        return chiTietHoaDonNhapList.size();
    }

}
