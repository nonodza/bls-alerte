package com.bls.rendezvous;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DemoAppointmentMonitor extends Activity {

    private WebView webView;
    private TextView statusText;
    private TextView resultText;
    private Button scanButton;

    private static final String DEMO_URL =
            "https://demo.easyappointments.org/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createScreen();
        configureWebView();

        webView.loadUrl(DEMO_URL);
    }

    private void createScreen() {

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 16, 16, 16);
        root.setBackgroundColor(Color.rgb(246, 247, 252));

        TextView title = new TextView(this);
        title.setText("Easy!Appointments Monitor");
        title.setTextSize(21);
        title.setTextColor(Color.rgb(45, 25, 110));
        title.setGravity(Gravity.CENTER);
        title.setPadding(8, 12, 8, 16);

        root.addView(title);

        statusText = new TextView(this);
        statusText.setText("جاري فتح موقع التجربة...");
        statusText.setTextSize(14);
        statusText.setTextColor(Color.DKGRAY);
        statusText.setPadding(8, 8, 8, 12);

        root.addView(statusText);

        scanButton = new Button(this);
        scanButton.setText("فحص أيام ديسمبر 2026");
        scanButton.setEnabled(false);

        root.addView(scanButton);

        resultText = new TextView(this);
        resultText.setText(
                "اختر الخدمة ومقدم الخدمة أولاً، ثم افتح شهر ديسمبر."
        );
        resultText.setTextSize(16);
        resultText.setTextColor(Color.rgb(35, 45, 65));
        resultText.setPadding(12, 16, 12, 16);

        ScrollView resultScroll = new ScrollView(this);
        resultScroll.addView(resultText);

        LinearLayout.LayoutParams resultParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        1
                );

        root.addView(resultScroll, resultParams);

        webView = new WebView(this);

        LinearLayout.LayoutParams webParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        0,
                        3
                );

        root.addView(webView, webParams);

        setContentView(root);

        scanButton.setOnClickListener(v -> scanDecember());
    }

    private void configureWebView() {

        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);

        webView.addJavascriptInterface(
                new MonitorBridge(),
                "DemoMonitor"
        );

        webView.setWebChromeClient(new WebChromeClient());

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public void onPageFinished(
                    WebView view,
                    String url
            ) {
                statusText.setText(
                        "الموقع جاهز. اختر Shift و Exécutant."
                );

                scanButton.setEnabled(true);
            }
        });
    }

    private void scanDecember() {

        statusText.setText("جاري فحص التقويم...");

        resultText.setText("");

        String script =
                "(function() {" +

                "try {" +

                "var inputs = document.querySelectorAll('input');" +
                "var fp = null;" +

                "for (var i = 0; i < inputs.length; i++) {" +
                " if (inputs[i]._flatpickr) {" +
                "   fp = inputs[i]._flatpickr;" +
                "   break;" +
                " }" +
                "}" +

                "if (!fp) {" +
                " DemoMonitor.onResult(" +
                " JSON.stringify({error:'CALENDAR_NOT_FOUND'})" +
                " ); return;" +
                "}" +

                "if (fp.currentYear !== 2026 || fp.currentMonth !== 11) {" +
                " DemoMonitor.onResult(" +
                " JSON.stringify({" +
                " error:'WRONG_MONTH'," +
                " year:fp.currentYear," +
                " month:fp.currentMonth + 1" +
                "}) ); return;" +
                "}" +

                "var days = [];" +

                "var cells = fp.calendarContainer.querySelectorAll(" +
                "'.flatpickr-day'" +
                ");" +

                "cells.forEach(function(day) {" +

                " if (!day.dateObj) return;" +

                " var d = day.dateObj;" +

                " if (d.getFullYear() !== 2026 || d.getMonth() !== 11) return;" +

                " if (day.classList.contains('flatpickr-disabled')) return;" +

                " if (day.classList.contains('prevMonthDay')) return;" +

                " if (day.classList.contains('nextMonthDay')) return;" +

                " days.push(d.getDate());" +

                "});" +

                "days.sort(function(a,b){return a-b;});" +

                "DemoMonitor.onResult(JSON.stringify({" +
                "year:2026, month:12, days:days" +
                "}));" +

                "} catch(e) {" +

                "DemoMonitor.onResult(JSON.stringify({" +
                "error:String(e)" +
                "}));" +

                "}" +

                "})();";

        webView.evaluateJavascript(script, null);
    }

    private class MonitorBridge {

        @JavascriptInterface
        public void onResult(String json) {

            runOnUiThread(() -> displayResult(json));
        }
    }

    private void displayResult(String json) {

        try {

            JSONObject data = new JSONObject(json);

            if (data.has("error")) {

                String error = data.getString("error");

                if (error.equals("CALENDAR_NOT_FOUND")) {

                    statusText.setText(
                            "لم يتم العثور على التقويم بعد."
                    );

                    resultText.setText(
                            "اختر الخدمة ومقدم الخدمة وافتح التقويم، ثم أعد الفحص."
                    );

                } else if (error.equals("WRONG_MONTH")) {

                    statusText.setText(
                            "الشهر المعروض ليس ديسمبر 2026."
                    );

                    resultText.setText(
                            "الشهر الحالي: " +
                            data.optInt("month") + "/" +
                            data.optInt("year") +
                            "\nانتقل إلى ديسمبر 2026 ثم أعد الفحص."
                    );

                } else {

                    statusText.setText("تعذر قراءة التقويم.");

                    resultText.setText(error);
                }

                return;
            }

            JSONArray days = data.getJSONArray("days");

            if (days.length() == 0) {

                statusText.setText(
                        "لم يتم العثور على أيام متاحة."
                );

                resultText.setText(
                        "قد تكون الأيام كلها غير متاحة، أو أن طريقة عرض التقويم تحتاج إلى ضبط."
                );

                return;
            }

            StringBuilder output = new StringBuilder();

            output.append("December 2026\n\n");
            output.append("Available days:\n");

            for (int i = 0; i < days.length(); i++) {

                output.append("• ");
                output.append(days.getInt(i));
                output.append("\n");
            }

            output.append("\nTotal: ");
            output.append(days.length());

            statusText.setText("اكتمل فحص التقويم.");

            resultText.setText(output.toString());

        } catch (Exception e) {

            statusText.setText("خطأ في قراءة النتيجة.");

            resultText.setText(e.getMessage());
        }
    }

    @Override
    public void onBackPressed() {

        if (webView != null && webView.canGoBack()) {

            webView.goBack();

        } else {

            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {

        if (webView != null) {

            webView.removeJavascriptInterface("DemoMonitor");
            webView.destroy();
        }

        super.onDestroy();
    }
}
