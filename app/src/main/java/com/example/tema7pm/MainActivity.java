package com.example.tema7pm;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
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

    private SoundPool soundPool;
    private int sound1, sound2, sound3, sound4;
    private Button soundButton1, soundButton2, soundButton3, soundButton4;

    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste para EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);

        // MediaPlayer y SeekBar
        songName = findViewById(R.id.textView);
        seekBar = findViewById(R.id.seekBar);
        currentTime = findViewById(R.id.textView2);
        totalTime = findViewById(R.id.textView3);
        playButton = findViewById(R.id.button2);
        pauseButton = findViewById(R.id.button3);

        mediaPlayer = MediaPlayer.create(this, R.raw.falling_musica_de_fondo_electronica);
        songName.setText("Falling (Ft. eSoreni)");

        seekBar.setMax(mediaPlayer.getDuration());
        updateTotalTime();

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

        // ---- SoundPool ----
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(4)
                .setAudioAttributes(audioAttributes)
                .build();

        sound1 = soundPool.load(this, R.raw.sonido1, 1);
        sound2 = soundPool.load(this, R.raw.sonido2, 1);
        sound3 = soundPool.load(this, R.raw.sonido3, 1);
        sound4 = soundPool.load(this, R.raw.sonido4, 1);


        soundButton1 = findViewById(R.id.button);
        soundButton2 = findViewById(R.id.button4);
        soundButton3 = findViewById(R.id.button5);
        soundButton4 = findViewById(R.id.button6);

        soundButton1.setOnClickListener(v -> soundPool.play(sound1, 1, 1, 0, 0, 1));
        soundButton2.setOnClickListener(v -> soundPool.play(sound2, 1, 1, 0, 0, 1));
        soundButton3.setOnClickListener(v -> soundPool.play(sound3, 1, 1, 0, 0, 1));
        soundButton4.setOnClickListener(v -> soundPool.play(sound4, 1, 1, 0, 0, 1));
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

    private void updateTotalTime() {
        int duration = mediaPlayer.getDuration() / 1000;
        int minutes = duration / 60;
        int seconds = duration % 60;
        totalTime.setText(minutes + ":" + (seconds < 10 ? "0" + seconds : seconds));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
        handler.removeCallbacksAndMessages(null);
    }
}
