package com.example.myapplicationnewnewnew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final int[] avatars = new int[]{
            R.drawable.ggs,
            R.drawable.ggs0,
            R.drawable.ggs2,
            R.drawable.ggs3
    };
    private int avatarIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView ivAvatar = findViewById(R.id.ivAvatar);
        View btnPrev = findViewById(R.id.btnPrevAvatar);
        View btnNext = findViewById(R.id.btnNextAvatar);
        EditText etFullName = findViewById(R.id.etFullName);
        EditText etRole = findViewById(R.id.etRole);
        RadioGroup rgTheme = findViewById(R.id.rgTheme);
        CompoundButton swDarkMode = findViewById(R.id.swDarkMode);
        View btnCreateCard = findViewById(R.id.btnCreateCard);

        ivAvatar.setImageResource(avatars[avatarIndex]);

        btnPrev.setOnClickListener(v -> {
            avatarIndex = (avatarIndex - 1 < 0) ? avatars.length - 1 : avatarIndex - 1;
            ivAvatar.setImageResource(avatars[avatarIndex]);
        });

        btnNext.setOnClickListener(v -> {
            avatarIndex = (avatarIndex + 1) % avatars.length;
            ivAvatar.setImageResource(avatars[avatarIndex]);
        });

        btnCreateCard.setOnClickListener(v -> {
            int checkedId = rgTheme.getCheckedRadioButtonId();
            String theme;
            if (checkedId == R.id.rbClassic) {
                theme = "Classic";
            } else if (checkedId == R.id.rbColorful) {
                theme = "Colorful";
            } else {
                theme = "Modern";
            }

            String enteredName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
            String fullName = enteredName.isEmpty() ? "John Doe" : enteredName;

            String enteredRole = etRole.getText() != null ? etRole.getText().toString().trim() : "";
            String role = enteredRole.isEmpty() ? "UX/UI Designer" : enteredRole;

            Intent intent = new Intent(MainActivity.this, PreviewActivity.class);
            intent.putExtra("FULL_NAME", fullName);
            intent.putExtra("ROLE", role);
            intent.putExtra("THEME", theme);
            intent.putExtra("DARK_MODE", swDarkMode != null && swDarkMode.isChecked());
            intent.putExtra("AVATAR_RES", avatars[avatarIndex]);
            startActivity(intent);
        });
    }
}