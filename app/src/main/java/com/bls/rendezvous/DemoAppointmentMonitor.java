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

    // Independent network log
    private StringBuilder networkLog = new StringBuilder();
    private boolean networkCaptureActive = false;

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

        // COPY DIAGNOSTIC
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

        // DIAGNOSE CALENDAR
        TextView scanButton = new TextView(this);
        scanButton.setText("DIAGNOSE CALENDAR");
        scanButton.setTextColor(Color.WHITE);
        scanButton.setTextSize(15);
        scanButton.setTypeface(null,
                android.graphics.Typeface.BOLD);
        scanButton.setGravity(Gravity.CENTER);
        scanButton.setPadding(8, 14, 8, 14);
        scanButton.setBackgroundColor(Color.rgb(45, 65, 150));

        root.addView(
                scanButton,
                new LinearLayout.LayoutParams(-1, dp(48))
        );

        // CAPTURE NETWORK
        TextView networkButton = new TextView(this);
        networkButton.setText("CAPTURE NETWORK");
        networkButton.setTextColor(Color.WHITE);
        networkButton.setTextSize(15);
        networkButton.setTypeface(null,
                android.graphics.Typeface.BOLD);
        networkButton.setGravity(Gravity.CENTER);
        networkButton.setPadding(8, 14, 8, 14);
        networkButton.setBackgroundColor(Color.rgb(25, 125, 105));

        root.addView(
                networkButton,
                new LinearLayout.LayoutParams(-1, dp(48))
        );

        networkButton.setOnClickListener(
                v -> captureNetworkRequests()
        );

        // COPY NETWORK LOG
        TextView copyNetworkButton = new TextView(this);
        copyNetworkButton.setText("COPY NETWORK LOG");
        copyNetworkButton.setTextColor(Color.WHITE);
        copyNetworkButton.setTextSize(15);
        copyNetworkButton.setTypeface(null,
                android.graphics.Typeface.BOLD);
        copyNetworkButton.setGravity(Gravity.CENTER);
        copyNetworkButton.setPadding(8, 14, 8, 14);
        copyNetworkButton.setBackgroundColor(Color.rgb(55, 75, 140));

        root.addView(
                copyNetworkButton,
                new LinearLayout.LayoutParams(-1, dp(48))
        );

        copyNetworkButton.setOnClickListener(v -> {

            String log = networkLog.toString();

            if (log.trim().isEmpty()) {
                Toast.makeText(
                        this,
                        "No network requests captured.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            ClipboardManager clipboard =
                    (ClipboardManager)
                    getSystemService(CLIPBOARD_SERVICE);

            clipboard.setPrimaryClip(
                    ClipData.newPlainText("Network Log", log)
            );

            Toast.makeText(
                    this,
                    "Network log copied.",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // WEBVIEW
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
            resultText.setText("Page is not loaded.");
            return;
        }

        resultText.setText(
                "جاري فحص التقويم والتاريخ والساعات..."
        );

        String js =
                "(function() {" +
                "try {" +

                "var out = {" +
                "test: 'BRIDGE_OK'," +
                "title: document.title," +
                "url: location.href," +
                "currentDate: ''," +
                "calendarMonth: ''," +
                "calendarDays: []," +
                "availableHours: []," +
                "availableCount: 0" +
                "};" +

                // Selected calendar day
                "var selected = document.querySelectorAll(" +
                "'.flatpickr-day.selected, " +
                ".datepicker-days .active, " +
                ".ui-datepicker-current-day, " +
                "[aria-selected=true]');" +

                "selected.forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "var value = el.getAttribute('aria-label') || " +
                "el.getAttribute('data-date') || " +
                "el.textContent || '';" +
                "if(value.trim()) {" +
                "out.currentDate = value.trim();" +
                "}" +
                "}" +
                "});" +

                // Calendar month
                "var months = document.querySelectorAll(" +
                "'.flatpickr-current-month, " +
                ".datepicker-switch, " +
                ".ui-datepicker-title');" +

                "months.forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width && r.height) {" +
                "out.calendarMonth = el.textContent.trim();" +
                "}" +
                "});" +

                // Calendar days
                "document.querySelectorAll('.flatpickr-day').forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(!r.width || !r.height) return;" +

                "out.calendarDays.push({" +
                "day: el.textContent.trim()," +
                "className: String(el.className)," +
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

                "CalendarBridge.onResult(JSON.stringify(out));" +

                "} catch(e) {" +
                "CalendarBridge.onError(String(e));" +
                "}" +
                "})()";

        webView.evaluateJavascript(js, value -> {

            if (value == null) {
                runOnUiThread(() -> {
                    resultText.append(
                            "\n\nملاحظة: لم يرجع JavaScript قيمة مباشرة، " +
                            "ننتظر نتيجة Bridge."
                    );
                });
            }
        });
    }

    // =====================================================
    // NETWORK REQUEST CAPTURE
    // =====================================================

    private void captureNetworkRequests() {

        if (webView == null || !pageLoaded) {
            resultText.setText("Page is not loaded.");
            return;
        }

        // Reset independent network log
        networkLog.setLength(0);
        networkCaptureActive = true;

        resultText.setText(
                "NETWORK CAPTURE ACTIVE\n\n" +
                "اختر يومًا مختلفًا في التقويم.\n" +
                "بعد ذلك اضغط COPY NETWORK LOG."
        );

        String js =
                "(function() {" +

                "if(window.__slotTraceInstalled) {" +
                "CalendarBridge.onNetworkRequest(" +
                "'INFO','Network capture is already active');" +
                "return;" +
                "}" +

                "window.__slotTraceInstalled = true;" +

                // Safe URL: keep path and parameter names only
                "function safeUrl(raw) {" +
                "try {" +
                "var u = new URL(raw, location.href);" +
                "var keys = [];" +
                "u.searchParams.forEach(function(v,k) {" +
                "if(keys.indexOf(k) === -1) keys.push(k);" +
                "});" +
                "return u.origin + u.pathname +" +
                "(keys.length ? '?params=' + keys.join(',') : '');" +
                "} catch(e) {" +
                "return 'URL_UNAVAILABLE';" +
                "}" +
                "}" +

                // Capture Fetch
                "if(window.fetch) {" +
                "var originalFetch = window.fetch;" +
                "window.fetch = function() {" +
                "try {" +
                "var input = arguments[0];" +
                "var method = 'GET';" +
                "var url = input;" +
                "if(input && typeof input === 'object') {" +
                "url = input.url || input;" +
                "}" +
                "if(arguments[1] && arguments[1].method) {" +
                "method = arguments[1].method;" +
                "}" +
                "CalendarBridge.onNetworkRequest(" +
                "'FETCH ' + method," +
                "safeUrl(String(url)));" +
                "} catch(e) {}" +
                "return originalFetch.apply(this, arguments);" +
                "};" +
                "}" +

                // Capture XMLHttpRequest
                "if(window.XMLHttpRequest) {" +
                "var originalOpen = XMLHttpRequest.prototype.open;" +
                "XMLHttpRequest.prototype.open = function(method,url) {" +
                "this.__slotMethod = method;" +
                "this.__slotUrl = url;" +
                "return originalOpen.apply(this, arguments);" +
                "};" +

                "var originalSend = XMLHttpRequest.prototype.send;" +
                "XMLHttpRequest.prototype.send = function() {" +
                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR ' + (this.__slotMethod || 'UNKNOWN')," +
                "safeUrl(String(this.__slotUrl || '')));" +
                "} catch(e) {}" +
                "return originalSend.apply(this, arguments);" +
                "};" +
                "}" +

                "CalendarBridge.onNetworkRequest(" +
                "'STATUS','Network capture installed');" +

                "})();";

        webView.evaluateJavascript(js, null);
    }

    // =====================================================
    // JAVASCRIPT BRIDGE
    // =====================================================

    private class Bridge {

        @JavascriptInterface
        public void onNetworkRequest(String method, String url) {

            runOnUiThread(() -> {

                if (!networkCaptureActive || networkLog == null) {
                    return;
                }

                // Limit log size
                if (networkLog.length() > 30000) {
                    networkLog.delete(
                            0,
                            networkLog.length() - 20000
                    );
                }

                networkLog.append("\n")
                        .append(method)
                        .append("\n")
                        .append(url)
                        .append("\n");
            });
        }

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

                    text.append("DIAGNOSTIC STATUS: SUCCESS\n\n");

                    text.append("PAGE:\n")
                            .append(data.optString("title"))
                            .append("\n\n");

                    text.append("SELECTED DATE:\n")
                            .append(data.optString(
                                    "currentDate",
                                    "Not detected"
                            ))
                            .append("\n\n");

                    text.append("CALENDAR MONTH:\n")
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

                            JSONObject day = days.getJSONObject(i);

                            text.append("Day: ")
                                    .append(day.optString("day"))
                                    .append(" | Disabled: ")
                                    .append(day.optBoolean("disabled"))
                                    .append(" | Selected: ")
                                    .append(day.optBoolean("selected"))
                                    .append(" | Today: ")
                                    .append(day.optBoolean("today"))
                                    .append(" | Class: ")
                                    .append(day.optString("className"))
                                    .append("\n");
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

                            JSONObject hour = hours.getJSONObject(i);

                            text.append(hour.optString("time"));

                            if (hour.optBoolean("selected")) {
                                text.append(" [SELECTED]");
                            }

                            text.append("\n");
                        }

                    } else {

                        text.append(
                                "No available hours found.\n"
                        );
                    }

                    text.append("\nPAGE URL:\n")
                            .append(data.optString("url"));

                    resultText.setText(text.toString());

                } catch (Exception e) {

                    resultText.setText(
                            "Diagnostic parsing error:\n" +
                            e.getMessage() +
                            "\n\nReceived:\n" + json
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

        networkCaptureActive = false;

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
