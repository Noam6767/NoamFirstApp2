package com.example.noamsfirstapp2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity
        implements OnClickListener,
        CompoundButton.OnCheckedChangeListener,
        SeekBar.OnSeekBarChangeListener {

    Switch switch1;
    private ImageView imgNoam;

    TextView tvUserName;
    Button btnSendMessage;
    Button btnFollow;

    @SuppressLint("MissingInflatedId")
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

        Button btnNoam = findViewById(R.id.btnNoam);
        btnNoam.setOnClickListener(this);


        switch1 = findViewById(R.id.switch1);
        switch1.setOnCheckedChangeListener(this);

        SeekBar seekBar = findViewById(R.id.seekBar);
        seekBar.setOnSeekBarChangeListener(this);

        tvUserName = findViewById(R.id.tvUserName);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        btnFollow = findViewById(R.id.btnFollow);


        btnSendMessage.setOnClickListener(this);
        btnFollow.setOnClickListener(this);

        imgNoam = findViewById(R.id.imgNoam);
    }


    @Override
    public void onClick(View v) {

        if (R.id.btnFollow == v.getId()) {
            Toast.makeText(this, R.string.opening_chat, Toast.LENGTH_SHORT).show();
        }

        if (R.id.btnSendMessage == v.getId()) {
            Toast.makeText(this, R.string.started_following, Toast.LENGTH_SHORT).show();
            btnSendMessage.setText(R.string.following);
            Log.d("RINAT",btnFollow.getText().toString());

        }


    }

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
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
}
