package com.example.btday84;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.btday84.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvPhone, tvAgeGender;
    private Button btnBack;
    private FirebaseAuth mAuth;
    private DatabaseReference db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance().getReference();

        tvName = findViewById(R.id.tvProfName);
        tvEmail = findViewById(R.id.tvProfEmail);
        tvPhone = findViewById(R.id.tvProfPhone);
        tvAgeGender = findViewById(R.id.tvProfAgeGender);
        btnBack = findViewById(R.id.btnBack);

        loadUserProfile();

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadUserProfile() {
        String uid = mAuth.getCurrentUser().getUid();
        db.child("users").child(uid).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                User user = snapshot.getValue(User.class);
                if (user != null) {
                    tvName.setText("Tên: " + user.getName());
                    tvEmail.setText("Email: " + user.getEmail());
                    tvPhone.setText("SĐT: " + user.getPhone());
                    tvAgeGender.setText("Tuổi: " + user.getAge() + " | Giới tính: " + user.getGender());
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Lỗi tải thông tin", Toast.LENGTH_SHORT).show();
            }
        });
    }
}