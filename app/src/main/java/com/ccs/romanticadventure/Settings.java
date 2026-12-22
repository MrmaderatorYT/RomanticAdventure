package com.ccs.romanticadventure;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.ccs.romanticadventure.data.PreferenceConfig;

public class Settings extends Activity {
    private MediaPlayer player;
    private float volume;
    private TextView volumeText;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_settings);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        volume = Math.max(0f, Math.min(1f, PreferenceConfig.getVolumeLevel(this)));
        volumeText = findViewById(R.id.volume_text);
        SeekBar seek = findViewById(R.id.volume_set);
        seek.setProgress(Math.round(volume * 100));
        updateVolume();
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                volume = progress / 100f;
                PreferenceConfig.setVolumeLevel(Settings.this, volume);
                updateVolume();
            }
            @Override public void onStartTrackingTouch(SeekBar bar) { }
            @Override public void onStopTrackingTouch(SeekBar bar) { }
        });
        Switch auto = findViewById(R.id.switch_anim);
        auto.setChecked(PreferenceConfig.getAnimSwitchValue(this));
        TextView speedLabel = findViewById(R.id.text_speed_label);
        SeekBar speed = findViewById(R.id.text_speed);
        speed.setProgress(75 - PreferenceConfig.getTextDelay(this));
        updateSpeedLabel(speedLabel, speed.getProgress());
        speed.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                PreferenceConfig.setTextDelay(Settings.this, 75 - progress);
                updateSpeedLabel(speedLabel, progress);
            }
            @Override public void onStartTrackingTouch(SeekBar bar) { }
            @Override public void onStopTrackingTouch(SeekBar bar) { }
        });
        TextView delayLabel = findViewById(R.id.auto_delay_label);
        SeekBar delay = findViewById(R.id.auto_delay);
        delay.setProgress((PreferenceConfig.getAutoDelay(this) - 1000) / 500);
        updateDelayLabel(delayLabel, delay.getProgress());
        delay.setEnabled(auto.isChecked());
        auto.setOnCheckedChangeListener((button, checked) -> {
            PreferenceConfig.setAnimSwitchValue(this, checked);
            delay.setEnabled(checked);
        });
        delay.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar bar, int progress, boolean fromUser) {
                PreferenceConfig.setAutoDelay(Settings.this, 1000 + progress * 500);
                updateDelayLabel(delayLabel, progress);
            }
            @Override public void onStartTrackingTouch(SeekBar bar) { }
            @Override public void onStopTrackingTouch(SeekBar bar) { }
        });
        findViewById(R.id.back).setOnClickListener(v -> finish());
    }
    private void updateSpeedLabel(TextView label, int progress) {
        label.setText(progress == 75 ? "Швидкість тексту  ·  миттєво" : "Швидкість тексту  ·  " + Math.round(progress * 100f / 75) + "%");
    }
    private void updateDelayLabel(TextView label, int progress) {
        int halfSeconds = 2 + progress;
        label.setText("Пауза автопрокручування  ·  " + (halfSeconds / 2) + (halfSeconds % 2 == 0 ? "" : ",5") + " с");
    }
    private void updateVolume() {
        volumeText.setText("Гучність музики  ·  " + Math.round(volume * 100) + "%");
        if (player != null) player.setVolume(volume, volume);
    }
    @Override protected void onResume() {
        super.onResume();
        player = MediaPlayer.create(this, R.raw.intro);
        if (player != null) { player.setLooping(true); player.setVolume(volume, volume); player.start(); }
    }
    @Override protected void onPause() {
        if (player != null) { player.release(); player = null; }
        super.onPause();
    }
}
