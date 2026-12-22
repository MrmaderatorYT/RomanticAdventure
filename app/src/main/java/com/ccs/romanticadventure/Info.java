package com.ccs.romanticadventure;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

public class Info extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_info);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        ((TextView) findViewById(R.id.textView)).setText("Візуальна новела про Івана, його родину та загадкові сни.\n\nКОМАНДА\nMr_maderator_YT — код, графіка, сюжет\nCostic Antonii (ssokeer) — QA, сюжет\namygoxy — графіка, тестування\nman_humor — тестування\n\nІлюстрації створені за допомогою DALL·E 3.");
        findViewById(R.id.back).setOnClickListener(v -> finish());
    }
}
