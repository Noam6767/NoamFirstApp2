package com.example.noamsfirstapp2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
        implements View.OnClickListener,
        CompoundButton.OnCheckedChangeListener,
        SeekBar.OnSeekBarChangeListener {

    private Button btnNoam;
    private SwitchCompat switch1;
    private ImageView imgNoam;
    private ImageView imgNoam2;
    private SeekBar seekBar;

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

        btnNoam = findViewById(R.id.btnNoam);
        btnNoam.setOnClickListener(this);


        switch1 = findViewById(R.id.switch1);
        switch1.setOnCheckedChangeListener(this);

        seekBar = findViewById(R.id.seekBar);
        seekBar.setOnSeekBarChangeListener(this);

        // תיקון הבאג: מסנכרנים את התמונות למיקום הפס כבר בעליית האפליקציה
        updateImages(seekBar.getProgress());
    }

    // progress 0 = רק img2 נראית, progress מקסימלי = רק img נראית
    private void updateImages(int progress) {
        float alpha = progress / (float) seekBar.getMax();
        imgNoam.setAlpha(alpha);
        imgNoam2.setAlpha(1f - alpha);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btnNoam) {
            Toast.makeText(MainActivity.this, "NoamKing", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean b) {
        if (b) {
            imgNoam.setVisibility(View.VISIBLE);
            Toast.makeText(MainActivity.this, "true", Toast.LENGTH_SHORT).show();
        } else {
            imgNoam.setVisibility(View.INVISIBLE);
            Toast.makeText(MainActivity.this, "false", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        updateImages(progress);
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}