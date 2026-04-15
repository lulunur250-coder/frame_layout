package com.example.framelayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Kenalan dulu sama komponen yang ada di XML tadi
    private EditText etUser, etPass;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan nama layout di bawah sesuai dengan nama file XML kamu (misal: activity_main)
        setContentView(R.layout.activity_main);

        // Hubungkan variabel dengan ID yang kamu buat di XML
        etUser = findViewById(R.id.etUserFrame);
        etPass = findViewById(R.id.etPassFrame);
        btnLogin = findViewById(R.id.btnLoginFrame);

        // Kasih aksi pas tombol LOGIN diklik
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUser.getText().toString();
                String password = etPass.getText().toString();

                // Logika sederhana: cek kalau inputnya kosong atau tidak
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Isi dulu dong username & passwordnya!", Toast.LENGTH_SHORT).show();
                } else {
                    // Di sini kamu bisa tambahin logika cek login ke database atau sekadar pop-up sukses
                    Toast.makeText(MainActivity.this, "Halo " + username + ", Kamu berhasil login!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}