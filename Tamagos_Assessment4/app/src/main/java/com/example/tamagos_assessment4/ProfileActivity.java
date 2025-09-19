package com.example.tamagos_assessment4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText etFullName, etCourse, etDepartment;
    Button btnSaveShow, btnChooseImage;
    ImageView imgProfile;
    Uri imageUri; // To hold selected image

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etFullName = findViewById(R.id.etFullName);
        etCourse = findViewById(R.id.etCourse);
        etDepartment = findViewById(R.id.etDepartment);
        btnSaveShow = findViewById(R.id.btnSaveShow);
        btnChooseImage = findViewById(R.id.btnChooseImage);
        imgProfile = findViewById(R.id.imgProfile);

        // Image Picker
        ActivityResultLauncher<String> pickImageLauncher =
                registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                    if (uri != null) {
                        imageUri = uri;
                        imgProfile.setImageURI(uri);
                    }
                });

        btnChooseImage.setOnClickListener(v -> pickImageLauncher.launch("image/*"));

        // Save and Show Profile
        btnSaveShow.setOnClickListener(v -> {
            String name = etFullName.getText().toString();
            String course = etCourse.getText().toString();
            String dept = etDepartment.getText().toString();

            Intent intent = new Intent(ProfileActivity.this, DetailsActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("course", course);
            intent.putExtra("dept", dept);

            if (imageUri != null) {
                intent.putExtra("imageUri", imageUri.toString());
            }

            startActivity(intent);
        });
    }
}