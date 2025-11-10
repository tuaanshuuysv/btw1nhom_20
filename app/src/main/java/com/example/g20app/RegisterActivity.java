package com.example.g20app;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etFullName, etEmail, etPassword, etConfirmPassword;
    private MaterialButton btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String full = etFullName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString();
            String pass2 = etConfirmPassword.getText().toString();

            if (full.isEmpty() || email.isEmpty() || pass.isEmpty() || pass2.isEmpty()) {
                show("Vui lòng nhập đầy đủ thông tin");
                return;
            }
            if (!pass.equals(pass2)) {
                show("Mật khẩu không trùng khớp");
                return;
            }

            show("✅ Demo UI — gửi yêu cầu tạo tài khoản & chuyển sang màn OTP");
            // TODO: Gửi request API tạo tài khoản
            // TODO: Intent -> OTPActivity
        });
    }

    private void show(String m) {
        Toast.makeText(this, m, Toast.LENGTH_SHORT).show();
    }
}