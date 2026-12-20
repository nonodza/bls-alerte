package com.bls.rendezvous;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class DemoAppointmentMonitor extends Activity {

    private TextView statusText;
    private TextView resultText;
    private Button startButton;
    private Button stopButton;

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createScreen();
    }

    private GradientDrawable makeBackground(
            int color,
            int radius
    ) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(radius));
        return bg;
    }

    private TextView makeText(
            String value,
            int size,
            int color
    ) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        return text;
    }

    private void createScreen() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(18));
        root.setBackgroundColor(Color.rgb(246, 247, 252));

        TextView title = makeText(
                "Appointment Monitor",
                23,
                Color.rgb(45, 25, 110)
        );

        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(18), 0, dp(22));

        root.addView(title);

        LinearLayout statusCard = new LinearLayout(this);
        statusCard.setOrientation(LinearLayout.VERTICAL);
        statusCard.setPadding(dp(18), dp(18), dp(18), dp(18));
        statusCard.setBackground(
                makeBackground(Color.WHITE, 16)
        );

        TextView statusLabel = makeText(
                "MONITORING STATUS",
                12,
                Color.GRAY
        );

        statusCard.addView(statusLabel);

        statusText = makeText(
                "Monitoring is stopped",
                18,
                Color.rgb(90, 100, 120)
        );

        statusText.setTypeface(null, Typeface.BOLD);
        statusText.setPadding(0, dp(10), 0, 0);

        statusCard.addView(statusText);

        root.addView(statusCard);

        TextView monthTitle = makeText(
                "TARGET: DECEMBER 2026",
                14,
                Color.rgb(45, 25, 110)
        );

        monthTitle.setTypeface(null, Typeface.BOLD);
        monthTitle.setPadding(dp(4), dp(24), 0, dp(12));

        root.addView(monthTitle);

        startButton = new Button(this);
        startButton.setText("START MONITORING");
        startButton.setTextColor(Color.WHITE);
        startButton.setBackground(
                makeBackground(Color.rgb(22, 163, 110), 13)
        );

        root.addView(
                startButton,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(52)
                )
        );

        stopButton = new Button(this);
        stopButton.setText("STOP MONITORING");
        stopButton.setTextColor(Color.WHITE);
        stopButton.setBackground(
                makeBackground(Color.rgb(75, 85, 105), 13)
        );

        LinearLayout.LayoutParams stopParams =
                new LinearLayout.LayoutParams(-1, dp(52));

        stopParams.topMargin = dp(10);

        root.addView(stopButton, stopParams);

        TextView resultTitle = makeText(
                "SCAN RESULTS",
                14,
                Color.rgb(45, 25, 110)
        );

        resultTitle.setTypeface(null, Typeface.BOLD);
        resultTitle.setPadding(dp(4), dp(25), 0, dp(12));

        root.addView(resultTitle);

        resultText = makeText(
                "No scan results yet.",
                15,
                Color.rgb(55, 65, 85)
        );

        resultText.setPadding(dp(16), dp(18), dp(16), dp(18));
        resultText.setBackground(
                makeBackground(Color.WHITE, 14)
        );

        ScrollView scroll = new ScrollView(this);
        scroll.addView(resultText);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        -1,
                        0,
                        1
                )
        );

        setContentView(root);

        startButton.setOnClickListener(v -> {
            statusText.setText("Preparing monitor...");
            resultText.setText(
                    "The scanning engine is not connected yet."
            );
        });

        stopButton.setOnClickListener(v -> {
            statusText.setText("Monitoring is stopped");
        });
    }
}
