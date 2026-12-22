package com.ccs.romanticadventure;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import com.ccs.romanticadventure.data.PreferenceConfig;
import com.ccs.romanticadventure.system.ExitConfirmationDialog;

public class MainActivity extends Activity {
    private MediaPlayer player;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        fullscreen();
        findViewById(R.id.startBtn).setOnClickListener(v -> startActivity(new Intent(this, Game_First_Activity.class)));
        findViewById(R.id.settings).setOnClickListener(v -> startActivity(new Intent(this, Settings.class)));
        findViewById(R.id.info).setOnClickListener(v -> startActivity(new Intent(this, Info.class)));
    }

    private void fullscreen() {
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    }

    @Override protected void onResume() {
        super.onResume();
        player = MediaPlayer.create(this, R.raw.intro);
        if (player != null) {
            float volume = Math.max(0f, Math.min(1f, PreferenceConfig.getVolumeLevel(this)));
            player.setLooping(true);
            player.setVolume(volume, volume);
            player.start();
        }
    }

    @Override protected void onPause() {
        if (player != null) { player.release(); player = null; }
        super.onPause();
    }

    @Override public void onBackPressed() { ExitConfirmationDialog.showExitConfirmationDialog(this); }
    public void exit() { finish(); }
}
