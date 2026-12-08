package com.example.splashapp;

import android.os.Bundle;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    ImageButton play;

    ImageButton pause;

    MediaPlayer amazing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        play=findViewById(R.id.PlayButton);
        pause=findViewById(R.id.PauseButton);
        amazing=MediaPlayer.create(this, R.raw.amazing);

    }

    public void Play(View v)
    {
        amazing.start();
        play.setEnabled(false);
        pause.setEnabled(true);
    }

    public void Pause(View v)
    {
        amazing.pause();
        pause.setEnabled(false);
        play.setEnabled(true);
    }
}
