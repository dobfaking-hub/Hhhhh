package com.bot.patchpanic;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 100, 50, 50);

        TextView info = new TextView(this);
        info.setText("1. Izinkan Overlay\n2. Aktifkan Aksesibilitas 'PatchPanic Bot'\n3. Buka game Patch Panic");
        info.setTextSize(16);

        Button btnOverlay = new Button(this);
        btnOverlay.setText("1. Buka Izin Overlay");
        btnOverlay.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        });

        Button btnAccess = new Button(this);
        btnAccess.setText("2. Buka Izin Aksesibilitas");
        btnAccess.setOnClickListener(v -> {
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
        });

        layout.addView(info);
        layout.addView(btnOverlay);
        layout.addView(btnAccess);
        setContentView(layout);
    }
}
