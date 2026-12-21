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
    private boolean networkCaptureActive = false;

    private final StringBuilder networkLog =
            new StringBuilder();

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
                "افتح التقويم واختر Shift و Exécutant."
        );
        resultText.setTextSize(14);
        resultText.setTextColor(Color.DKGRAY);
        resultText.setPadding(8, 12, 8, 12);

        TextView copyButton =
                createButton("COPY DIAGNOSTIC",
                        Color.rgb(45, 65, 150));

        root.addView(copyButton);

        copyButton.setOnClickListener(v -> {
            copyText(
                    "Calendar Diagnostic",
                    resultText.getText().toString(),
                    "Diagnostic copied successfully"
            );
        });

        ScrollView scroll = new ScrollView(this);
        scroll.addView(resultText);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(-1, dp(220))
        );

        TextView scanButton =
                createButton("DIAGNOSE CALENDAR",
                        Color.rgb(45, 65, 150));

        root.addView(scanButton);
        scanButton.setOnClickListener(v -> diagnose());

        TextView networkButton =
                createButton("CAPTURE NETWORK",
                        Color.rgb(25, 125, 105));

        root.addView(networkButton);
        networkButton.setOnClickListener(
                v -> captureNetworkRequests()
        );

        TextView copyNetworkButton =
                createButton("COPY NETWORK LOG",
                        Color.rgb(55, 75, 140));

        root.addView(copyNetworkButton);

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

            copyText(
                    "Network Log",
                    log,
                    "Network log copied"
            );
        });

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
            public void onPageFinished(
                    WebView view,
                    String url
            ) {
                super.onPageFinished(view, url);

                pageLoaded = true;

                resultText.setText(
                        "تم تحميل صفحة الحجز.\n" +
                        "اختر اليوم ثم اضغط DIAGNOSE CALENDAR."
                );
            }
        });

        root.addView(
                webView,
                new LinearLayout.LayoutParams(-1, 0, 1)
        );

        setContentView(root);

        webView.loadUrl(URL);
    }

    // =====================================================
    // UI HELPERS
    // =====================================================

    private TextView createButton(
            String text,
            int backgroundColor
    ) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(15);
        button.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );
        button.setGravity(Gravity.CENTER);
        button.setPadding(8, 14, 8, 14);
        button.setBackgroundColor(backgroundColor);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1,
                        dp(48)
                );

        params.topMargin = dp(5);
        params.bottomMargin = dp(5);

        button.setLayoutParams(params);

        return button;
    }

    private void copyText(
            String label,
            String value,
            String successMessage
    ) {

        ClipboardManager clipboard =
                (ClipboardManager)
                getSystemService(CLIPBOARD_SERVICE);

        if (clipboard == null) {
            Toast.makeText(
                    this,
                    "Clipboard unavailable",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        clipboard.setPrimaryClip(
                ClipData.newPlainText(label, value)
        );

        Toast.makeText(
                this,
                successMessage,
                Toast.LENGTH_SHORT
        ).show();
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
                "title: document.title," +
                "url: location.href," +
                "currentDate: ''," +
                "calendarMonth: ''," +
                "calendarDays: []," +
                "availableHours: []," +
                "availableCount: 0" +
                "};" +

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

        webView.evaluateJavascript(js, null);
    }

    // =====================================================
    // NETWORK REQUEST CAPTURE
    // =====================================================

    private void captureNetworkRequests() {

        if (webView == null || !pageLoaded) {
            resultText.setText("Page is not loaded.");
            return;
        }

        networkLog.setLength(0);
        networkCaptureActive = true;

        resultText.setText(
                "NETWORK CAPTURE ACTIVE\n\n" +
                "اختر يومًا مختلفًا في التقويم.\n" +
                "سيتم تسجيل التاريخ وعدد الساعات بعد الاستجابة."
        );

        String js =
                "(function() {" +

                "if(window.__slotTraceInstalled) {" +
                "CalendarBridge.onNetworkRequest(" +
                "'INFO','Capture already installed');" +
                "return;" +
                "}" +

                "window.__slotTraceInstalled = true;" +

                // SAFE URL
                "function safeUrl(raw) {" +
                "try {" +
                "var u = new URL(raw, location.href);" +
                "return u.origin + u.pathname;" +
                "} catch(e) {" +
                "return 'URL_UNAVAILABLE';" +
                "}" +
                "}" +

                // SELECTED DATE
                "function selectedDate() {" +
                "var el = document.querySelector('.flatpickr-day.selected');" +
                "if(!el) return 'DATE_NOT_DETECTED';" +
                "return el.getAttribute('aria-label') || " +
                "el.getAttribute('data-date') || " +
                "el.textContent.trim() || 'DATE_NOT_DETECTED';" +
                "}" +

                // VISIBLE HOURS COUNT
                "function visibleHoursCount() {" +
                "var count = 0;" +
                "document.querySelectorAll('button.available-hour').forEach(function(el) {" +
                "var r = el.getBoundingClientRect();" +
                "if(r.width > 0 && r.height > 0) count++;" +
                "});" +
                "return count;" +
                "}" +

                // HOURS SNAPSHOT
                "function recordHoursSnapshot() {" +
                "try {" +
                "var date = selectedDate();" +
                "var count = visibleHoursCount();" +
                "CalendarBridge.onNetworkRequest(" +
                "'HOURS SNAPSHOT | DATE: ' + date + " +
                "' | COUNT: ' + count," +
                "'Visible appointment-hour buttons');" +
                "} catch(e) {}" +
                "}" +

                // FETCH
                "if(window.fetch) {" +

                "var originalFetch = window.fetch;" +

                "window.fetch = function() {" +

                "var input = arguments[0];" +
                "var options = arguments[1] || {};" +
                "var method = options.method || 'GET';" +
                "var requestUrl = input;" +

                "if(input && typeof input === 'object') {" +
                "requestUrl = input.url || input;" +
                "if(input.method) method = input.method;" +
                "}" +

                "var cleanUrl = safeUrl(String(requestUrl));" +

                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'FETCH ' + method, cleanUrl);" +
                "} catch(e) {}" +

                "return originalFetch.apply(this, arguments)" +
                ".then(function(response) {" +

                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'FETCH RESPONSE ' + response.status, cleanUrl);" +
                "} catch(e) {}" +

                "return response;" +

                "}).catch(function(error) {" +

                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'FETCH ERROR', cleanUrl);" +
                "} catch(e) {}" +

                "throw error;" +
                "});" +

                "};" +
                "}" +

                // XHR
                "if(window.XMLHttpRequest) {" +

                "var originalOpen = XMLHttpRequest.prototype.open;" +

                "XMLHttpRequest.prototype.open = function(method,url) {" +
                "this.__slotMethod = method;" +
                "this.__slotUrl = safeUrl(String(url));" +
                "return originalOpen.apply(this, arguments);" +
                "};" +

                "var originalSend = XMLHttpRequest.prototype.send;" +

                "XMLHttpRequest.prototype.send = function() {" +

                "var xhr = this;" +
                "var isHoursRequest = " +
                "(xhr.__slotUrl || '').indexOf('get_available_hours') !== -1;" +

                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR ' + (xhr.__slotMethod || 'UNKNOWN')," +
                "xhr.__slotUrl || 'URL_UNAVAILABLE');" +
                "} catch(e) {}" +

                "if(isHoursRequest) {" +
                "xhr.addEventListener('load', function() {" +

                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR RESPONSE ' + xhr.status," +
                "xhr.__slotUrl || 'URL_UNAVAILABLE');" +
                "} catch(e) {}" +

                // Wait for page JavaScript to update the hours UI.
                "setTimeout(function() {" +
                "recordHoursSnapshot();" +
                "}, 500);" +

                "});" +

                "xhr.addEventListener('error', function() {" +
                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR ERROR'," +
                "xhr.__slotUrl || 'URL_UNAVAILABLE');" +
                "} catch(e) {}" +
                "});" +

                "} else {" +

                "xhr.addEventListener('load', function() {" +
                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR RESPONSE ' + xhr.status," +
                "xhr.__slotUrl || 'URL_UNAVAILABLE');" +
                "} catch(e) {}" +
                "});" +

                "xhr.addEventListener('error', function() {" +
                "try {" +
                "CalendarBridge.onNetworkRequest(" +
                "'XHR ERROR'," +
                "xhr.__slotUrl || 'URL_UNAVAILABLE');" +
                "} catch(e) {}" +
                "});" +

                "}" +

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
        public void onNetworkRequest(
                String method,
                String url
        ) {

            runOnUiThread(() -> {

                if (!networkCaptureActive ||
                        networkLog == null) {
                    return;
                }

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

                if (resultText != null) {
                    resultText.setText(
                            "JAVASCRIPT ERROR:\n" + error
                    );
                }
            });
        }

        @JavascriptInterface
        public void onResult(String json) {

            runOnUiThread(() -> {

                try {

                    JSONObject data =
                            new JSONObject(json);

                    StringBuilder text =
                            new StringBuilder();

                    text.append(
                            "DIAGNOSTIC STATUS: SUCCESS\n\n"
                    );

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

                    text.append("CALENDAR DAYS:\n");

                    JSONArray days =
                            data.optJSONArray("calendarDays");

                    if (days != null && days.length() > 0) {

                        for (int i = 0; i < days.length(); i++) {

                            JSONObject day =
                                    days.getJSONObject(i);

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

                    text.append("\nAVAILABLE HOURS COUNT: ")
                            .append(data.optInt("availableCount"))
                            .append("\n\n");

                    text.append("AVAILABLE HOURS:\n");

                    JSONArray hours =
                            data.optJSONArray("availableHours");

                    if (hours != null && hours.length() > 0) {

                        for (int i = 0; i < hours.length(); i++) {

                            JSONObject hour =
                                    hours.getJSONObject(i);

                            text.append(
                                    hour.optString("time")
                            );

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

        networkCaptureActive = false;

        if (webView != null) {

            webView.removeJavascriptInterface(
                    "CalendarBridge"
            );

            webView.stopLoading();
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }
}
