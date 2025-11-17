package com.example.tema7pm;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private TextView currentTime, totalTime, songName;
    private Button playButton, pauseButton;
    private Handler handler = new Handler();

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


        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);


        songName = findViewById(R.id.textView);
        seekBar = findViewById(R.id.seekBar);
        currentTime = findViewById(R.id.textView2);
        totalTime = findViewById(R.id.textView3);
        playButton = findViewById(R.id.button2);
        pauseButton = findViewById(R.id.button3);


        mediaPlayer = MediaPlayer.create(this, R.raw.falling_musica_de_fondo_electronica);
        songName.setText("Falling (Ft. eSoreni)");


        seekBar.setMax(mediaPlayer.getDuration());


        int duration = mediaPlayer.getDuration() / 1000;
        int minutes = duration / 60;
        int seconds = duration % 60;
        totalTime.setText(minutes + ":" + (seconds < 10 ? "0" + seconds : seconds));


        playButton.setOnClickListener(v -> {
            mediaPlayer.start();
            updateSeekBar();
        });


        pauseButton.setOnClickListener(v -> mediaPlayer.pause());


        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                    updateCurrentTime();
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void updateSeekBar() {
        seekBar.setProgress(mediaPlayer.getCurrentPosition());
        updateCurrentTime();
        if (mediaPlayer.isPlaying()) {
            handler.postDelayed(this::updateSeekBar, 1000);
        }
    }

    private void updateCurrentTime() {
        int current = mediaPlayer.getCurrentPosition() / 1000;
        int minutes = current / 60;
        int seconds = current % 60;
        currentTime.setText(minutes + ":" + (seconds < 10 ? "0" + seconds : seconds));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
