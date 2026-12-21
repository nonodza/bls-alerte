package com.bls.rendezvous;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class DemoAppointmentMonitor extends Activity {

    private WebView webView;
    private TextView resultText;

    private static final String URL =
            "https://demo.easyappointments.org/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(12, 12, 12, 12);

        TextView title = new TextView(this);
        title.setText("Calendar Diagnostic");
        title.setTextSize(20);
        title.setTextColor(Color.rgb(45, 25, 110));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        resultText = new TextView(this);
        resultText.setText(
                "افتح التقويم واختر Shift و Exécutant ثم اضغط زر الفحص."
        );
        resultText.setTextSize(14);
        resultText.setTextColor(Color.DKGRAY);
        resultText.setPadding(8, 12, 8, 12);

        TextView copyButton = new TextView(this);
        copyButton.setText("COPY DIAGNOSTIC");
        copyButton.setTextSize(14);
        copyButton.setTextColor(Color.WHITE);
        copyButton.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );
        copyButton.setGravity(Gravity.CENTER);
        copyButton.setPadding(8, 14, 8, 14);
        copyButton.setBackgroundColor(
                Color.rgb(45, 65, 150)
        );

        copyButton.setOnClickListener(v -> {

            ClipboardManager clipboard =
                    (ClipboardManager)
                            getSystemService(CLIPBOARD_SERVICE);

            ClipData clip = ClipData.newPlainText(
                    "Calendar Diagnostic",
                    resultText.getText().toString()
            );

            clipboard.setPrimaryClip(clip);

            Toast.makeText(
                    this,
                    "Diagnostic copied successfully",
                    Toast.LENGTH_SHORT
            ).show();
        });

        root.addView(copyButton);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(resultText);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(220)
                )
        );

        TextView scanButton = new TextView(this);
        scanButton.setText("DIAGNOSE CALENDAR");
        scanButton.setTextColor(Color.WHITE);
        scanButton.setTextSize(15);
        scanButton.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );
        scanButton.setGravity(Gravity.CENTER);
        scanButton.setPadding(8, 14, 8, 14);
        scanButton.setBackgroundColor(
                Color.rgb(45, 65, 150)
        );

        root.addView(scanButton);

        webView = new WebView(this);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);

        webView.addJavascriptInterface(
                new Bridge(),
                "CalendarBridge"
        );

        webView.setWebViewClient(new WebViewClient());

        root.addView(
                webView,
                new LinearLayout.LayoutParams(
                        -1,
                        0,
                        1
                )
        );

        setContentView(root);

        scanButton.setOnClickListener(v -> diagnose());

        webView.loadUrl(URL);
    }

    private int dp(int value) {
        return (int) (
                value *
                getResources().getDisplayMetrics().density
        );
    }

    // =====================================================
    // CALENDAR DIAGNOSTIC
    // =====================================================

    private void diagnose() {

        resultText.setText(
                "جاري فحص التاريخ والأيام والمواعيد..."
        );

        String js =
                "(function() {" +

                "var out = {" +
                "title: document.title," +
                "currentDate: ''," +
                "calendarMonth: ''," +
                "calendarDays: []," +
                "availableHours: []," +
                "availableCount: 0" +
                "};" +

                // Selected date
                "var selectedSelectors = [" +
                "'.flatpickr-day.selected'," +
                "'.datepicker-days .active'," +
                "'.ui-datepicker-current-day'," +
                "[aria-selected='true']" +
                "];" +

                "selectedSelectors.forEach(function(selector) {" +
                "document.querySelectorAll(selector).forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "out.currentDate = (" +
                "el.getAttribute('aria-label') || " +
                "el.getAttribute('data-date') || " +
                "el.textContent || ''" +
                ").trim();" +
                "}" +
                "});" +
                "});" +

                // Calendar days
                "document.querySelectorAll('.flatpickr-day').forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(!r.width || !r.height) return;" +

                "out.calendarDays.push({" +
                "text: el.textContent.trim()," +
                "className: el.className," +
                "disabled: el.classList.contains('flatpickr-disabled')," +
                "selected: el.classList.contains('selected')," +
                "today: el.classList.contains('today')," +
                "dateLabel: el.getAttribute('aria-label') || ''" +
                "});" +
                "});" +

                // Available appointment hours
                "document.querySelectorAll('button.available-hour').forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(!r.width || !r.height) return;" +

                "out.availableHours.push({" +
                "time: el.textContent.trim()," +
                "selected: el.classList.contains('selected-hour')" +
                "});" +
                "});" +

                "out.availableCount = out.availableHours.length;" +

                // Calendar month
                "var monthCandidates = document.querySelectorAll(" +
                "'.flatpickr-current-month, .datepicker-switch, .ui-datepicker-title'" +
                ");" +

                "monthCandidates.forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "out.calendarMonth = el.textContent.trim();" +
                "}" +
                "});" +

                "CalendarBridge.onResult(JSON.stringify(out));" +

                "})();";

        webView.evaluateJavascript(js, null);
    }

    // =====================================================
    // JAVASCRIPT BRIDGE
    // =====================================================

    private class Bridge {

        @JavascriptInterface
        public void onResult(String json) {

            runOnUiThread(() -> {

                try {

                    JSONObject data = new JSONObject(json);

                    StringBuilder text = new StringBuilder();

                    text.append("PAGE: ")
                            .append(data.optString("title"))
                            .append("\n\n");

                    text.append("SELECTED DATE: ")
                            .append(data.optString(
                                    "currentDate",
                                    "Not detected"
                            ))
                            .append("\n");

                    text.append("CALENDAR MONTH: ")
                            .append(data.optString(
                                    "calendarMonth",
                                    "Not detected"
                            ))
                            .append("\n\n");

                    // Calendar days
                    text.append("CALENDAR DAYS:\n");

                    JSONArray days =
                            data.optJSONArray("calendarDays");

                    if (days != null && days.length() > 0) {

                        for (int i = 0; i < days.length(); i++) {

                            text.append(
                                    days.getJSONObject(i).toString(2)
                            ).append("\n");
                        }

                    } else {

                        text.append(
                                "No calendar day elements found.\n"
                        );
                    }

                    // Available hours
                    text.append("\nAVAILABLE HOURS COUNT: ")
                            .append(data.optInt("availableCount"))
                            .append("\n\n");

                    text.append("AVAILABLE HOURS:\n");

                    JSONArray hours =
                            data.optJSONArray("availableHours");

                    if (hours != null && hours.length() > 0) {

                        for (int i = 0; i < hours.length(); i++) {

                            text.append(
                                    hours.getJSONObject(i).toString(2)
                            ).append("\n");
                        }

                    } else {

                        text.append(
                                "No available hours found.\n"
                        );
                    }

                    resultText.setText(text.toString());

                } catch (Exception e) {

                    resultText.setText(
                            "Diagnostic error: " +
                            e.getMessage()
                    );
                }
            });
        }
    }

    // =====================================================
    // DESTROY
    // =====================================================

    @Override
    protected void onDestroy() {

        if (webView != null) {

            webView.removeJavascriptInterface(
                    "CalendarBridge"
            );

            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }
}
