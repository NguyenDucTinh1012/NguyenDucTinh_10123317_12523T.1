package com.example.quanlycuahangdientu.UI;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast; // Thêm Toast để thông báo

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlycuahangdientu.Adapter.SessionManager;
import com.example.quanlycuahangdientu.BUS.TaiKhoanBUS;
import com.example.quanlycuahangdientu.DTO.TaiKhoanDTO;
import com.example.quanlycuahangdientu.R;
import com.example.quanlycuahangdientu.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        // Đọc dữ liệu đã lưu
        SharedPreferences pref = getSharedPreferences("LOGIN", MODE_PRIVATE);
        binding.edtUserName.setText(pref.getString("username", ""));
        binding.edtPassword.setText(pref.getString("password", ""));
        binding.cbRemember.setChecked(pref.getBoolean("remember", false));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TaiKhoanBUS tkbus = new TaiKhoanBUS(this);

        binding.btnLogin.setOnClickListener(v -> {
            // Dùng trim() để loại bỏ khoảng trắng dư thừa ở đầu/cuối
            String user = binding.edtUserName.getText().toString().trim();
            String pass = binding.edtPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            TaiKhoanDTO tk = tkbus.dangNhap(user, pass);

            if (tk != null) {

                // Lưu username hiện tại
                SessionManager.tenDangNhap = tk.getTenDangNhap();

                SharedPreferences.Editor editor = pref.edit();

                if (binding.cbRemember.isChecked()) {
                    editor.putString("username", user);
                    editor.putString("password", pass);
                    editor.putBoolean("remember", true);
                } else {
                    editor.clear();
                }

                editor.commit();

                Intent i = new Intent(MainActivity.this, home.class);

                i.putExtra("username", tk.getTenDangNhap());
                i.putExtra("vaitro", tk.getVaiTro());

                startActivity(i);
                finish();

            } else {
                // Thông báo nếu sai tài khoản để bạn biết lý do tại sao nó không lưu
                Toast.makeText(this, "Tên đăng nhập hoặc mật khẩu không đúng", Toast.LENGTH_SHORT).show();
            }
        });
    }
}