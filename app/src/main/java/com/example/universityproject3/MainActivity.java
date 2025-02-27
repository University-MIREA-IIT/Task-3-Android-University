package com.example.universityproject3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DataObj data = new DataObj(null, null);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button backButton = findViewById(R.id.backButton);
        backButton.setVisibility(View.INVISIBLE);
        if (data.getLastActivity() != null) {
            backButton.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        DataObj _data = (DataObj) getIntent().getSerializableExtra("data");

        Button backButton = findViewById(R.id.backButton);
        backButton.setVisibility(View.INVISIBLE);
        if (_data != null) {
            data = _data;
            if (data.getLastActivity() != null) {
                backButton.setVisibility(View.VISIBLE);
            }
        }
    }

    public void goNextActivity(View view) throws IllegalAccessException, InstantiationException {
        Intent intent = new Intent(this, ActivityLinear.class);
        data.setLastActivity(MainActivity.class);
        intent.putExtra("data", data);
        startActivity(intent);
    }

    public void goPreviousActivity(View view) {
        Intent intent = new Intent(this, data.getLastActivity());
        data.setLastActivity(MainActivity.class);
        intent.putExtra("data", data);
        startActivity(intent);
    }
}