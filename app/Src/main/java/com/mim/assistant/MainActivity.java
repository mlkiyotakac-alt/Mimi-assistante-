package com.mim.assistant;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(60, 60, 60, 60);

        TextView title = new TextView(this);
        title.setText("Mim");
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);

        TextView text = new TextView(this);
        text.setText("Active le service d'accessibilité pour que Mim détecte l'application ouverte.");
        text.setTextSize(18);
        text.setGravity(Gravity.CENTER);
        text.setPadding(0, 40, 0, 40);

        Button button = new Button(this);
        button.setText("Activer Mim");
        button.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
        });

        layout.addView(title);
        layout.addView(text);
        layout.addView(button);

        setContentView(layout);
    }
}
