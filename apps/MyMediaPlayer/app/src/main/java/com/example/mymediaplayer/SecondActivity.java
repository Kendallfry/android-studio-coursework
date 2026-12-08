package com.example.mymediaplayer;

import android.os.Bundle;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
// The image button variables below are used for the play/pause buttons on my second page
    ImageButton play;
    ImageButton playb;
    ImageButton playc;


// Media player variables below will allow the
// mp3 files in the app to be run.
    MediaPlayer mj;

    MediaPlayer kdot;

    MediaPlayer sza;


    ImageButton currentButton;
    MediaPlayer currentPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        // all play/pause buttons are attached to the
        // above variables by their id's in the xml file
        play=findViewById(R.id.play1);
        playb=findViewById(R.id.play2);
        playc=findViewById(R.id.play3);

        // all mp3 files are attached to their raw file locations below
        mj=MediaPlayer.create(this, R.raw.mj_bad);
        kdot=MediaPlayer.create(this, R.raw.kendrick_trees);
        sza=MediaPlayer.create(this, R.raw.sza_love);

    }
    // The "Play" methods below from lines 49-119 will  allow media to play when their image button is pressed.
    // The methods will also check to see if any other media is playing.
    // If there is media playing, whichever image button that was pressed to play it, will
    // change from the play button, to the pause button until the button is pressed again, pausing the
    // song and reverting the pause button image back to play.


    public void Play(View v)
    {
        if (mj.isPlaying())
        {
            mj.pause();
            play.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
        // Because of teh "stopCurrentSong" method, if one media is playing, and another button is pressed, the current
        // media playing will pause, its button will revert back to the play image
        // Then the song who had its button most recently pressed will play and the
        // play image button for the song will revert to the pause image.
            stopCurrentSong();

            mj.start();
            play.setImageResource(R.drawable.pause_button);

            currentPlayer = mj;
            currentButton = play;
        }
    }



    public void Play2(View v)
    {
        if (kdot.isPlaying())
        {
            kdot.pause();
            playb.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            kdot.start();
            playb.setImageResource(R.drawable.pause_button);

            currentPlayer = kdot;
            currentButton = playb;
        }
    }


    public void Play3(View v)
    {
        if (sza.isPlaying())
        {
            sza.pause();
            playc.setImageResource(R.drawable.play_button);
            currentPlayer = null;
            currentButton = null;

        }

        else
        {
            stopCurrentSong();

            sza.start();
            playc.setImageResource(R.drawable.pause_button);

            currentPlayer = sza;
            currentButton = playc;
        }
    }

    // the method below will stop the current playing song
    // if another image button is pressed for a differnt song
    public void stopCurrentSong()
    {
        if (currentPlayer != null)
        {
            currentPlayer.pause();
            currentButton.setImageResource(R.drawable.play_button);
        }
    }
}

