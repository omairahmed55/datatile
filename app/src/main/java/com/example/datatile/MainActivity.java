package com.example.datatile;

import android.app.Activity;
import android.content.Intent;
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
        layout.setPadding(48, 96, 48, 48);

        TextView text = new TextView(this);
        text.setTextSize(18);
        text.setText("1. Tap the button below, find Data Tile in the list and allow usage access.\n\n"
                + "2. Swipe down twice, tap the pencil icon and drag the \"Data usage\" tile into your active tiles.");

        Button button = new Button(this);
        button.setText("Grant usage access");
        button.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)));

        layout.addView(text);
        layout.addView(button);
        setContentView(layout);
    }
}
