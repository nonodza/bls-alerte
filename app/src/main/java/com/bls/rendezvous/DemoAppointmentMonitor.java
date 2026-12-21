package com.bls.rendezvous;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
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
    private boolean pageLoaded = false;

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
        copyButton.setTypeface(null,
                android.graphics.Typeface.BOLD);
        copyButton.setGravity(Gravity.CENTER);
        copyButton.setPadding(8, 14, 8, 14);
        copyButton.setBackgroundColor(Color.rgb(45, 65, 150));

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
                new LinearLayout.LayoutParams(-1, dp(220))
        );

        TextView scanButton = new TextView(this);
        scanButton.setText("DIAGNOSE CALENDAR");
        scanButton.setTextColor(Color.WHITE);
        scanButton.setTextSize(15);
        scanButton.setTypeface(null,
                android.graphics.Typeface.BOLD);
        scanButton.setGravity(Gravity.CENTER);
        scanButton.setPadding(8, 14, 8, 14);
        scanButton.setBackgroundColor(Color.rgb(45, 65, 150));

        root.addView(scanButton);

        webView = new WebView(this);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);

        webView.addJavascriptInterface(
                new Bridge(),
                "CalendarBridge"
        );

        webView.setWebChromeClient(new WebChromeClient());

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);

                pageLoaded = true;

                resultText.setText(
                        "تم تحميل صفحة الحجز.\n" +
                        "اختر اليوم المطلوب ثم اضغط DIAGNOSE CALENDAR."
                );
            }
        });

        root.addView(
                webView,
                new LinearLayout.LayoutParams(-1, 0, 1)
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

        if (webView == null || !pageLoaded) {

            resultText.setText(
                    "الصفحة لم تكتمل بعد. انتظر تحميل التقويم."
            );

            return;
        }

        resultText.setText(
                "جاري فحص التاريخ والأيام والمواعيد..."
        );

        String js =
                "(function() {" +

                "try {" +

                "var out = {" +
                "title: document.title," +
                "currentDate: ''," +
                "calendarMonth: ''," +
                "calendarDays: []," +
                "availableHours: []," +
                "availableCount: 0," +
                "url: location.href" +
                "};" +

                // Selected date
                "var selectedSelectors = [" +
                "'.flatpickr-day.selected'," +
                "'.datepicker-days .active'," +
                "'.ui-datepicker-current-day'," +
                "[aria-selected='true']," +
                "[aria-pressed='true']" +
                "];" +

                "selectedSelectors.forEach(function(selector) {" +
                "document.querySelectorAll(selector).forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "var value = el.getAttribute('aria-label') || " +
                "el.getAttribute('data-date') || " +
                "el.getAttribute('data-day') || " +
                "el.textContent || '';" +
                "if(value.trim()) out.currentDate = value.trim();" +
                "}" +
                "});" +
                "});" +

                // Calendar days
                "var daySelectors = [" +
                "'.flatpickr-day'," +
                "'.datepicker-days td'," +
                "'.ui-datepicker-calendar td'," +
                "[data-date]" +
                "];" +

                "daySelectors.forEach(function(selector) {" +
                "document.querySelectorAll(selector).forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(!r.width || !r.height) return;" +
                "if(el.children.length && !el.classList.contains('flatpickr-day')) return;" +

                "out.calendarDays.push({" +
                "text: el.textContent.trim()," +
                "className: String(el.className)," +
                "disabled: el.classList.contains('flatpickr-disabled') || " +
                "el.classList.contains('disabled') || " +
                "el.getAttribute('aria-disabled') === 'true'," +
                "selected: el.classList.contains('selected') || " +
                "el.classList.contains('active') || " +
                "el.getAttribute('aria-selected') === 'true'," +
                "dateLabel: el.getAttribute('aria-label') || " +
                "el.getAttribute('data-date') || ''" +
                "});" +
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
                "var monthSelectors = [" +
                "'.flatpickr-current-month'," +
                "'.datepicker-switch'," +
                "'.ui-datepicker-title'" +
                "];" +

                "monthSelectors.forEach(function(selector) {" +
                "document.querySelectorAll(selector).forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "out.calendarMonth = el.textContent.trim();" +
                "}" +
                "});" +
                "});" +

                "CalendarBridge.onResult(JSON.stringify(out));" +

                "} catch(error) {" +
                "CalendarBridge.onError(String(error));" +
                "}" +

                "})();";

        webView.evaluateJavascript(js, value -> {

            if (value == null || "null".equals(value)) {

                resultText.setText(
                        "لم يرجع JavaScript أي نتيجة.\n" +
                        "أعد المحاولة وأرسل لي التشخيص."
                );
            }
        });
    }

    // =====================================================
    // JAVASCRIPT BRIDGE
    // =====================================================

    private class Bridge {

        @JavascriptInterface
        public void onError(String error) {

            runOnUiThread(() -> {
                resultText.setText(
                        "JAVASCRIPT ERROR:\n" + error
                );
            });
        }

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
                        text.append("No calendar day elements found.\n");
                    }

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
                        text.append("No available hours found.\n");
                    }

                    text.append("\nPAGE URL:\n")
                            .append(data.optString("url"));

                    resultText.setText(text.toString());

                } catch (Exception e) {

                    resultText.setText(
                            "Diagnostic parsing error:\n" +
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
