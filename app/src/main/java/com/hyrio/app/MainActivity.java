package com.hyrio.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(40, 40, 40, 40);
        layout.setBackgroundColor(Color.rgb(247, 249, 255));

        TextView title = new TextView(this);
        title.setText("Hyrio");
        title.setTextSize(36);
        title.setTextColor(Color.rgb(36, 73, 180));
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Connecting clients and workers");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.DKGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 20, 0, 0);

        TextView message = new TextView(this);
        message.setText("Welcome! Hyrio is under development.");
        message.setTextSize(15);
        message.setTextColor(Color.GRAY);
        message.setGravity(Gravity.CENTER);
        message.setPadding(0, 35, 0, 0);

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(message);

        setContentView(layout);
    }
          }
