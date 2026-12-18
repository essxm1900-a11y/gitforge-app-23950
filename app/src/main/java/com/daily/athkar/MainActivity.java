package com.daily.athkar;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SharedPreferences prefs;
    private TextView counterValue;
    private TextView totalValue;
    private int count;
    private int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("counter_store", MODE_PRIVATE);
        count = prefs.getInt("count", 0);
        total = prefs.getInt("total", 0);

        counterValue = findViewById(R.id.counter_value);
        totalValue = findViewById(R.id.total_value);

        Button countButton = findViewById(R.id.count_button);
        countButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                count++;
                prefs.edit().putInt("count", count).apply();
                render();
            }
        });

        Button resetButton = findViewById(R.id.reset_button);
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                count = 0;
                prefs.edit().putInt("count", 0).apply();
                render();
                Toast.makeText(MainActivity.this, R.string.reset_done, Toast.LENGTH_SHORT).show();
            }
        });

        Button saveButton = findViewById(R.id.save_button);
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                total += count;
                count = 0;
                prefs.edit().putInt("count", 0).putInt("total", total).apply();
                render();
                Toast.makeText(MainActivity.this, R.string.saved_total, Toast.LENGTH_SHORT).show();
            }
        });

        counterValue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                count++;
                prefs.edit().putInt("count", count).apply();
                render();
            }
        });

        render();
    }

    private void render() {
        counterValue.setText(String.valueOf(count));
        totalValue.setText(getString(R.string.total_label) + ": " + total);
    }
}
