package com.example.tamagos_assessment4;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    TextView tvDetails;
    Button btnShare, btnBack;
    ImageView imgProfileDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        tvDetails = findViewById(R.id.tvDetails);
        btnShare = findViewById(R.id.btnShare);
        btnBack = findViewById(R.id.btnBack);
        imgProfileDetails = findViewById(R.id.imgProfileDetails);

        // Receive data
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String course = intent.getStringExtra("course");
        String dept = intent.getStringExtra("dept");
        String imageUriString = intent.getStringExtra("imageUri");

        String details = "Full Name: " + name + "\nCourse/Yr/Sec: " + course + "\nDepartment: " + dept;
        tvDetails.setText(details);

        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            imgProfileDetails.setImageURI(imageUri);
        }

        // Share details
        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, details);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        // Back to Home
        btnBack.setOnClickListener(v -> {
            Intent homeIntent = new Intent(DetailsActivity.this, MainActivity.class);
            homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(homeIntent);
        });
    }
}
