package com.example.universityproject3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityConstraint extends AppCompatActivity {

    DataObj data = new DataObj(null, null);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_constraint);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        data = (DataObj) getIntent().getSerializableExtra("data");

        Button backButton = findViewById(R.id.backButton);
        backButton.setVisibility(View.INVISIBLE);
        if (data.getLastActivity() != null) {
            backButton.setVisibility(View.VISIBLE);
        }
    }

    public void goNextActivity(View view) {
        Intent intent = new Intent(this, ActivityFrame.class);
        data.setLastActivity(ActivityConstraint.class);
        intent.putExtra("data", data);
        startActivity(intent);
    }

    public void goPreviousActivity(View view) {
        Intent intent = new Intent(this, data.getLastActivity());
        intent.putExtra("data", data);
        startActivity(intent);
    }
}