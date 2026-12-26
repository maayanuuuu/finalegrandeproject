package com.example.myapplicationnewnewnew;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class PreviewActivity extends AppCompatActivity {

    private boolean isActive = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        LinearLayout llPreviewRoot = findViewById(R.id.llPreviewRoot);
        TextView tvHeaderTitle = findViewById(R.id.tvPreviewHeaderTitle);
        MaterialCardView cvCard = findViewById(R.id.cvCard);
        ImageView ivPreviewAvatar = findViewById(R.id.ivPreviewAvatar);
        TextView tvPreviewFullName = findViewById(R.id.tvPreviewFullName);
        TextView tvPreviewRole = findViewById(R.id.tvPreviewRole);
        TextView tvPreviewStatusBadge = findViewById(R.id.tvPreviewStatusBadge);
        Button btnEditCard = findViewById(R.id.btnEditCard);

        Intent intent = getIntent();
        String rawName = intent.getStringExtra("FULL_NAME");
        String fullName = (rawName == null || rawName.trim().isEmpty()) ? "John Doe" : rawName;

        String rawRole = intent.getStringExtra("ROLE");
        String role = (rawRole == null || rawRole.trim().isEmpty()) ? "UX/UI Designer" : rawRole;

        String rawTheme = intent.getStringExtra("THEME");
        String theme = (rawTheme == null || rawTheme.trim().isEmpty()) ? "Modern" : rawTheme;

        int avatarRes = intent.getIntExtra("AVATAR_RES", R.drawable.ic_avatar_person);

        tvPreviewFullName.setText(fullName.toUpperCase());
        tvPreviewRole.setText(role.toUpperCase());
        ivPreviewAvatar.setImageResource(avatarRes);

        // Toggle Status Badge between ACTIVE and INACTIVE on click
        tvPreviewStatusBadge.setOnClickListener(v -> {
            isActive = !isActive;
            if (isActive) {
                tvPreviewStatusBadge.setText(R.string.active);
                tvPreviewStatusBadge.setBackgroundResource(R.drawable.bg_status_active);
            } else {
                tvPreviewStatusBadge.setText(R.string.inactive);
                tvPreviewStatusBadge.setBackgroundResource(R.drawable.bg_status_inactive);
            }
        });

        // Plain blue root background
        llPreviewRoot.setBackgroundColor(Color.parseColor("#1E3A8A"));
        tvHeaderTitle.setBackgroundColor(Color.parseColor("#0F172A"));

        // Apply card color based on theme
        if ("Classic".equalsIgnoreCase(theme)) {
            cvCard.setCardBackgroundColor(Color.parseColor("#1E293B"));
        } else if ("Colorful".equalsIgnoreCase(theme)) {
            cvCard.setCardBackgroundColor(Color.parseColor("#1E3A8A"));
        } else {
            // Modern
            cvCard.setCardBackgroundColor(Color.parseColor("#0F172A"));
        }

        btnEditCard.setOnClickListener(v -> finish());
    }
}