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
copyButton.setTypeface(null, android.graphics.Typeface.BOLD);
copyButton.setGravity(Gravity.CENTER);
copyButton.setPadding(8, 14, 8, 14);
copyButton.setBackgroundColor(Color.rgb(45, 65, 150));

copyButton.setOnClickListener(v -> {
    android.content.ClipboardManager clipboard =
            (android.content.ClipboardManager)
                    getSystemService(CLIPBOARD_SERVICE);

    android.content.ClipData clip =
            android.content.ClipData.newPlainText(
                    "Calendar Diagnostic",
                    resultText.getText().toString()
            );

    clipboard.setPrimaryClip(clip);

    android.widget.Toast.makeText(
            this,
            "Diagnostic copied successfully",
            android.widget.Toast.LENGTH_SHORT
    ).show();
});

root.addView(copyButton);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(resultText);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(-1, dp(180))
        );

        TextView scanButton = new TextView(this);
        scanButton.setText("DIAGNOSE CALENDAR");
        scanButton.setTextColor(Color.WHITE);
        scanButton.setTextSize(15);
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

        webView.setWebViewClient(new WebViewClient());

        root.addView(
                webView,
                new LinearLayout.LayoutParams(-1, 0, 1)
        );

        setContentView(root);

        scanButton.setOnClickListener(v -> diagnose());

        webView.loadUrl(URL);
    }

    private int dp(int value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }

    private void diagnose() {

        resultText.setText("جاري تشخيص التقويم...");

        String js =
                "(function() {" +
                "var out = {" +
                "url: location.href," +
                "title: document.title," +
                "inputs: []," +
                "calendarElements: []," +
                "buttons: []" +
                "};" +

                "document.querySelectorAll('input').forEach(function(e) {" +
                "out.inputs.push({" +
                "type:e.type," +
                "name:e.name," +
                "id:e.id," +
                "class:e.className" +
                "});" +
                "});" +

                "document.querySelectorAll(" +
                "'[class*=day], [class*=date], [class*=calendar]'" +
                ").forEach(function(e) {" +

                "if(out.calendarElements.length >= 100) return;" +

                "var s=getComputedStyle(e);" +

                "out.calendarElements.push({" +
                "tag:e.tagName," +
                "text:(e.innerText||'').trim().substring(0,30)," +
                "class:e.className," +
                "aria:e.getAttribute('aria-label')," +
                "disabled:e.getAttribute('aria-disabled')," +
                "color:s.color," +
                "background:s.backgroundColor," +
                "opacity:s.opacity" +
                "});" +
                "});" +

                "document.querySelectorAll('button').forEach(function(e) {" +
                "if(out.buttons.length >= 30) return;" +
                "out.buttons.push({" +
                "text:(e.innerText||'').trim()," +
                "class:e.className," +
                "disabled:e.disabled" +
                "});" +
                "});" +

                "CalendarBridge.onResult(JSON.stringify(out));" +
                "})();";

        webView.evaluateJavascript(js, null);
    }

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

                    text.append("INPUTS:\n")
                            .append(data.optJSONArray("inputs"))
                            .append("\n\n");

                    text.append("CALENDAR ELEMENTS:\n");

                    JSONArray elements =
                            data.optJSONArray("calendarElements");

                    if (elements != null) {
                        for (int i = 0; i < elements.length(); i++) {
                            text.append(elements.getJSONObject(i)
                                    .toString(2))
                                    .append("\n");
                        }
                    }

                    text.append("\nBUTTONS:\n")
                            .append(data.optJSONArray("buttons"));

                    resultText.setText(text.toString());

                } catch (Exception e) {
                    resultText.setText(
                            "Diagnostic error: " + e.getMessage()
                    );
                }
            });
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.removeJavascriptInterface("CalendarBridge");
            webView.destroy();
        }
        super.onDestroy();
    }
}
